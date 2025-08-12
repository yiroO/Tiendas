'use client';

import CustomDataGrid from '@/components/base/CustomDataGrid';
import { useAppDispatch, useAppSelector } from '@/config/hooks';
import { CustomPaginationSystemValue, InputCustomPagination, Role, RoleAccess, SystemValue, useFindSystemValueByCustomPaginationLazyQuery, useFindSystemValueByCustomPaginationQuery } from '@/graphql/schema';
import { InitialCustomPagination, mapToCustomPagination } from '@/interfaces/customPagination';
import { SystemValuesColumns } from '@/interfaces/systemValues';
import { Card, CardContent, CardHeader } from '@mui/material';
import { useRouter } from 'next/navigation';
import React, { FC, useEffect, useState } from 'react';
import _ from 'lodash';
import { openErrorModal } from '@/features/alert/errorAlertSlice';
import { ApolloError } from '@apollo/client';

const SystemValues: FC = () => {
    const router = useRouter();
    const dispatch = useAppDispatch();
    const roles = useAppSelector((state) => state.auth.user.roles);
    const superUser = useAppSelector((state) => state.auth.user.superUser);

    const [customPagination, setCustomPagination] = useState<InputCustomPagination>(InitialCustomPagination);
    const [list, setList] = useState<Array<SystemValue>>([]);
    const roleAccess: Array<RoleAccess> = (roles || [])
        .filter((role): role is Role => !!role)
        .filter((role: Role) => !_.isEmpty(role.accesses))
        .flatMap((role: Role) => role.accesses);

    const [fetchSystemValues, { data, loading, error }] = useFindSystemValueByCustomPaginationLazyQuery();

    const handleError = (error: ApolloError) => {
        dispatch(openErrorModal({
            alert: {
                title: error.name,
                message: error.message || 'A ocurrido un error del lado del servidor, contacte al administrador del sistema'
            },
            isModalOpen: true
        }));
    };

    useEffect(() => {
        fetchSystemValues({
            variables: {
                input: customPagination
            }
        });
    }, [customPagination]);

    useEffect(() => {
        if (data?.findSystemValueByCustomPagination) {
            setCustomPagination(mapToCustomPagination(data.findSystemValueByCustomPagination));
            setList(Array.isArray(data?.findSystemValueByCustomPagination?.list)
                ? data.findSystemValueByCustomPagination.list.filter((item): item is SystemValue => !!item)
                : []);
        }

        if (error) {
            handleError(error);
        }
    }, [data, error])

    const changeAlive = (id: number, alive: boolean) => { };

    return (
        <Card sx={{
            display: 'flex',
            flexDirection: 'column',
            height: '100%',
            overflowY: {
                xs: 'auto',
                sm: 'visible'
            }
        }}>
            <CardContent>
                <CardHeader title={'Valores del sistema'} />
                <CustomDataGrid columns={SystemValuesColumns({ isSuperUser: superUser, roleAccess }, router, changeAlive)}
                    loading={loading}
                    list={list}
                    customPagination={customPagination}
                    setCustomPagination={setCustomPagination}
                    type={'Valores del Sistema'} />
            </CardContent>
        </Card>
    );
};

export default SystemValues;