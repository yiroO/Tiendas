'use client';

import { useAppDispatch, useAppSelector } from '@/config/hooks';
import { closeInfoModal } from '@/features/alert/infoAlertSlice';
import { Card, CardActions, CardContent, CardHeader, Fab, Modal, Typography } from '@mui/material';
import React, { FC } from 'react';


const InfoModal: FC = () => {
    const dispatch = useAppDispatch();
    const { alert: { title, message }, isModalOpen } = useAppSelector((state) => state.infoAlert);

    const handleClose = async (): Promise<void> => {
        await dispatch(closeInfoModal());
    };

    return (
        <Modal
            keepMounted
            open={isModalOpen}
            aria-labelledby="Information Modal"
            aria-describedby="Modal used to manage all platform infos"
        >
            <Card sx={{
                position: 'absolute',
                top: '50%',
                left: '50%',
                transform: 'translate(-50%, -50%)',
                width: 'auto',
                borderTop: '4px solid',
                borderLeft: '4px solid',
                borderColor: 'info.dark',
                borderRadius: 5,
                boxShadow: 24,
                p: 4,
                bgcolor: 'text.secondary',
                color: 'primary.contrastText'
            }}>
                <CardHeader id='InfoTitle'
                    title={
                        <Typography variant='h4' gutterBottom>
                            {title}
                        </Typography>
                    }
                />
                <CardContent>
                    {(message !== '') &&
                        <Typography variant="body1" gutterBottom component="div">
                            {message}
                        </Typography>}
                </CardContent>
                <CardActions>
                    <Fab variant='extended' size='large' aria-label='close'
                        onClick={handleClose}
                        sx={{ bgcolor: 'info.dark', color: 'primary.contrastText' }}
                    >
                        {`Cerrar`}
                    </Fab>
                </CardActions>
            </Card>
        </Modal>
    );
};

export default InfoModal;