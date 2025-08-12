'use client';

import { useAppDispatch, useAppSelector } from '@/config/hooks';
import { closeErrorModal } from '@/features/alert/errorAlertSlice';
import { Box, Card, CardActions, CardContent, CardHeader, Fab, Modal, Paper, Typography } from '@mui/material';
import React from 'react';

const ErrorModal: React.FC = () => {
    const dispatch = useAppDispatch();
    const { alert: { title, message, body }, isModalOpen } = useAppSelector((state) => state.errorAlert);

    const handleClose = async () => {
        await dispatch(closeErrorModal());
    };

    return (
        <Modal
            keepMounted
            open={isModalOpen}
            aria-labelledby="Error Modal"
            aria-describedby="Modal used to manage all platform errors"
        >
            <Card sx={{
                position: 'absolute',
                top: '50%',
                left: '50%',
                transform: 'translate(-50%, -50%)',
                width: 'auto',
                borderTop: '4px solid',
                borderLeft: '4px solid',
                borderColor: 'error.dark',
                borderRadius: 5,
                boxShadow: 24,
                p: 4,
                bgcolor: 'text.secondary',
                color: 'primary.contrastText'
            }}>
                <CardHeader id='ErrorTitle'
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
                    {body &&
                        <Box>
                            <Typography variant="subtitle1" gutterBottom>
                                {'Datos adicionales'}
                            </Typography>
                            <Paper
                                style={{
                                    maxHeight: 200,
                                    overflow: 'auto',
                                    textAlign: 'center',
                                    padding: 2
                                }}
                                elevation={20}
                            >
                                <Typography variant="body2" color="text.secondary" component="div">
                                    {body.replace('ApolloError: ', '')}
                                </Typography>
                            </Paper>
                        </Box>
                    }
                </CardContent>
                <CardActions>
                    <Fab variant='extended' size='large' aria-label='close'
                        onClick={handleClose}
                        sx={{ bgcolor: 'error.dark', color: 'primary.contrastText' }}
                    >
                        {`Cerrar`}
                    </Fab>
                </CardActions>
            </Card>
        </Modal>
    );
};

export default ErrorModal;