'use client';

import React, { FC, Suspense } from 'react'
import { InitialValuesLoginForm } from '@/interfaces/auth'
import { LoginSchema } from '@/schemas/authSchema'
import { ErrorMessage, Field, Form, Formik, FormikHelpers } from 'formik'
import { useRouter } from 'next/navigation'
import { toFormikValidationSchema } from 'zod-formik-adapter'
import { Box, Button, Grid2, Paper, Skeleton } from '@mui/material';
import { CustomEmailField, CustomPasswordField, Subtitle, Title } from '@/components/CustomLoginField';
import Logo from '@/components/images/logo';
import LoginIcon from '@mui/icons-material/Login';
import { useAppDispatch } from '@/config/hooks';
import { openErrorModal } from '@/features/alert/errorAlertSlice';
import { IErrorModal, InitialErrorModalValues } from '@/interfaces';
import { setSession } from '@/features/auth/authThunks';
import { AuthRequest, useLoginMutation } from "@/graphql/schema";

const Login: FC = () => {
    const router = useRouter();
    const dispatch = useAppDispatch();
    const [login] = useLoginMutation();

    const handleSubmit = async (values: AuthRequest, { setSubmitting }: FormikHelpers<AuthRequest>) => {
        let errorModal: IErrorModal = InitialErrorModalValues;
        await login({
            variables: {
                input: values
            }
        }).then(async (response) => {
            if (response?.data?.login?.title === 'OK' && response?.data?.login?.data) {
                await dispatch(setSession(response?.data?.login?.data));
                router.push('/home');
            } else {
                errorModal = {
                    alert: {
                        title: response?.data?.login?.title ?? '',
                        message: response?.data?.login?.message ?? ''
                    },
                    isModalOpen: true
                };
            }
        }).catch((error) => {
            console.log('Error: ', error);
            errorModal = {
                isModalOpen: true,
                alert: {
                    ...errorModal.alert,
                    title: 'Error del Servidor',
                    body: error.message
                }
            };
        });
        errorModal.isModalOpen && dispatch(openErrorModal(errorModal));
        setSubmitting(false);
    }

    return (
        <Suspense
            fallback={<Box
                sx={{
                    width: '100%',
                    height: '100%',
                    display: 'flex',
                    justifyContent: 'center',
                }}
            >
                <Skeleton
                    sx={{ bgcolor: 'grey.500' }}
                    variant="rectangular"
                    width='100%'
                    height='100%'
                />
            </Box>}>
            <Box className='flex justify-center mt-20 sm:mt-10 md:mt-20 lg:mt-40'>
                <Formik initialValues={InitialValuesLoginForm}
                    validationSchema={toFormikValidationSchema(LoginSchema)}
                    onSubmit={handleSubmit}
                    className='w-full max-w-sm'
                >
                    {
                        ({ isSubmitting }) => (
                            <Paper className='rounded px-8 pt-6 pb-8 mb-4' elevation={24}>
                                <Grid2 container spacing={2} direction="column"
                                    sx={{
                                        justifyContent: "center",
                                        alignItems: "center",
                                    }}>
                                    <Grid2 container size={12} direction="column" spacing={0.5}
                                        sx={{
                                            justifyContent: "center",
                                            alignItems: "center",
                                        }}>
                                        <Grid2 key="logo" component={() => <Logo loading="lazy"
                                            className="object-cover object-contain w-2/4 sm:w-40 md:w-46 lg:w-48 xl:w-50 2xl:w-58"
                                        />} />
                                        <Grid2 key="title" component={Title} />
                                        <Grid2 key="subtitle" component={Subtitle} />
                                    </Grid2>
                                    <Grid2 container size={12} direction="column" spacing={0.5}
                                        sx={{
                                            justifyContent: "center",
                                            alignItems: "center",
                                        }}>
                                        <Form>
                                            <Box>
                                                <Field
                                                    id='user'
                                                    name='user'
                                                    type='text'
                                                >
                                                    {({ field, form }: any) => (
                                                        <CustomEmailField field={field} form={form} />
                                                    )}
                                                </Field>
                                                <ErrorMessage
                                                    name='user'
                                                    component="div"
                                                    className='my-2 bg-red-100 border-l-4 border-red-500 text-red-800 p-1 font-bold'
                                                />
                                            </Box>
                                            <Box>
                                                <Field
                                                    id='password'
                                                    name='password'
                                                    type='password'
                                                >
                                                    {({ field, form }: any) => (
                                                        <CustomPasswordField field={field} form={form} />
                                                    )}
                                                </Field>
                                                <ErrorMessage
                                                    name='password'
                                                    component="div"
                                                    className='my-2 bg-red-100 border-l-4 border-red-500 text-red-800 p-1 font-bold'
                                                />
                                            </Box>
                                            <Button
                                                loading={isSubmitting}
                                                fullWidth
                                                type="submit"
                                                component="button"
                                                variant="contained"
                                                loadingPosition="end"
                                                startIcon={<LoginIcon />}
                                                sx={{ mt: 2 }}
                                            >
                                                {`Iniciar Sesión`}
                                            </Button>
                                            {/* <input
                                                type='submit'
                                                disabled={isSubmitting}
                                                className='bg-gray-800 hover:bg-blue-900 w-full mt-5 p-2 text-white uppercase'
                                            /> */}
                                        </Form>
                                    </Grid2>
                                </Grid2>
                            </Paper>
                        )
                    }
                </Formik>
            </Box>
        </Suspense>
    )
}

export default Login
