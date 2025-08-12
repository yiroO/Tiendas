'use client';

import React, { FC, useEffect, useState } from 'react';
import { Button, Card, CardActions, CardContent, CardHeader, Divider, Grid2, Stack } from "@mui/material";
import { SystemValue, useFindSystemValueByIdQuery } from "@/graphql/schema";
import { useParams } from "next/navigation";
import { IErrorModal, InitialErrorModalValues } from "@/interfaces";
import { useAppDispatch } from "@/config/hooks";
import { openErrorModal } from "@/features/alert/errorAlertSlice";
import _ from 'lodash';
import BaseEntityDetails, { BEGridItem } from "@/components/base/BaseEntity";
import { InitialValuesISystemValue as initialValues } from '@/interfaces/systemValues';


const SystemValueDetails: FC = () => {
    const params = useParams<{ id: string }>();
    const dispatch = useAppDispatch();
    const { id } = params;
    const [systemValue, setSystemValue] = useState<SystemValue>(initialValues);
    const { data, loading } = useFindSystemValueByIdQuery({
        variables: {
            id: id
        }
    });

    useEffect(() => {
        let errorModal: IErrorModal = InitialErrorModalValues;
        if (data?.findSystemValueById?.title === 'OK' && data?.findSystemValueById?.data) {
            setSystemValue(data.findSystemValueById.data);
        } else if (data) {
            errorModal = {
                alert: {
                    title: data?.findSystemValueById?.title ?? '',
                    message: data?.findSystemValueById?.message ?? ''
                },
                isModalOpen: true
            }
        }
        errorModal.isModalOpen && dispatch(openErrorModal(errorModal));
    }, [id, data, loading]);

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
            <CardHeader title={'Valor del sistema'}
                subheader={!_.isEmpty(systemValue.id) && `Identificador: ${systemValue.id}`} />
            {systemValue !== initialValues && (
                <>
                    <CardContent>
                        <Grid2 container spacing={2} columns={{ xs: 2, sm: 10, md: 12, lg: 12 }}>
                            <Grid2 size={{ xs: 2, sm: 7, md: 8, lg: 8, xl: 10 }}>
                                <Stack spacing={2}>
                                    <BEGridItem lavel={'Tipo:'} loading={loading} value={systemValue.type} />
                                    <BEGridItem lavel={'Valor:'} loading={loading} value={systemValue.value} />
                                    <BEGridItem lavel={'Etiqueta:'} loading={loading} value={systemValue.showValue} />
                                </Stack>
                            </Grid2>
                            <Divider sx={{ my: 2 }} />
                            <BaseEntityDetails entity={systemValue} loading={loading} />
                        </Grid2>
                    </CardContent>
                    <CardActions sx={{ justifyContent: 'flex-end' }}>
                        <Button size='small' color='primary'>
                            Editar
                        </Button>
                    </CardActions>
                </>
            )}
        </Card>
    );
};

export default SystemValueDetails;