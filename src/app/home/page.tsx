'use client';

import { Box, Skeleton } from '@mui/material';
import React, { FC, Suspense } from 'react'

const Home: FC = () => {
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
            <Box>
                <h1>Welcome to the Home Page</h1>
                <p> <strong>TODO:</strong> 1.	En esta vista se añadirá una versión optimizada del “Portal de rastreo de guías”. Esta modificación se tiene prevista para el Spring #2, esto ya que se levantarán los requerimientos para conocer que roles visualizarán que cosas de la vista. Se buscará generalizar los componentes de detalles, ya que la vista base de la visualización de las guías deberá ser disponible para todos los usuarios independientemente de si han o no iniciado sesión. </p>
            </Box>
        </Suspense>
    );
}

export default Home;