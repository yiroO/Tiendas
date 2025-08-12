import React, { FC } from 'react';
import _ from 'lodash';
import { Chip, Grid2, Skeleton, Stack, Typography } from "@mui/material";

type IBaseEntityDParams = {
    alive?: boolean;
    createdBy: string;
    createdDate: string;
    lastModifiedBy?: string;
    lastModifiedDate?: string;
};

type IEntityParams = {
    loading: boolean;
    entity: IBaseEntityDParams | any;
};

export const isoFormatDate = (isoString: string) => !_.isEmpty(isoString) ?
    new Intl.DateTimeFormat("es-MX", {
        dateStyle: "long",
        timeStyle: "short",
    }).format(new Date(isoString)) : null;

export const TitleGridItem: FC<{ text: string }> = ({ text }) => (
    <Grid2 size={{ xs: 1, sm: 4, md: 4, lg: 4, xl: 3 }}>
        <Typography variant='subtitle2' color='text.secondary'>
            {text}
        </Typography>
    </Grid2>
);

export const ContentGridItem: FC<{ loading: boolean, text: string | null }> = ({ loading, text }) => (
    <Grid2 size={{ xs: 2, sm: 3, md: 4, lg: 4, xl: 3 }}>
        {loading ? (
            <Skeleton variant='text' />
        ) : (
            <Chip label={!_.isEmpty(text) ? text : ''} color='primary'
                variant='outlined' />
        )}
    </Grid2>
);

export const BEGridItem: FC<{ loading: boolean, lavel: string, value: string | null }> = ({ loading, lavel, value }) => (
    <Grid2 display="flex" justifyContent="center" alignItems="center" size="grow"
        sx={{ borderBottomColor: 'palette.divider', borderBottom: '1px solid', pb: 1 }}>
        <TitleGridItem text={lavel} />
        <ContentGridItem loading={loading} text={value} />
    </Grid2>
);

const BaseEntityDetails: FC<IEntityParams> = (params: IEntityParams) => {
    const { loading, entity } = params;
    const { alive, createdBy, createdDate, lastModifiedBy, lastModifiedDate } = entity;

    return (
        <Grid2 size={{ xs: 2, sm: 7, md: 8, lg: 8, xl: 10 }}>
            <Stack spacing={2}>
                {alive !== undefined && (
                    <BEGridItem lavel={'Estado del registro:'} loading={loading} value={alive ? 'Activo' : 'Inactivo'} />
                )}
                <BEGridItem lavel={'Registro creado por:'} loading={loading} value={createdBy} />
                <BEGridItem lavel={'Fecha de creación:'} loading={loading} value={isoFormatDate(createdDate)} />
                {!_.isEmpty(lastModifiedBy) && (
                    <BEGridItem lavel={'Actualizado por:'} loading={loading} value={lastModifiedBy} />
                )}
                {!_.isEmpty(lastModifiedDate) && (
                    <BEGridItem lavel={'Fecha de actualización:'} loading={loading}
                        value={isoFormatDate(lastModifiedDate)} />
                )}
            </Stack>
        </Grid2>
    );
};

export default BaseEntityDetails;