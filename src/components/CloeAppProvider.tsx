'use client';

import { Backdrop, CircularProgress, extendTheme } from '@mui/material';
import { AppProvider, DashboardLayout, Navigation } from '@toolpad/core';
import React, { ReactNode, useEffect, useState } from 'react'
import Logo from './images/logo';
import { usePathname, useRouter } from 'next/navigation';
import ErrorModal from './ErrorModal';
import { useAppDispatch, useAppSelector } from '@/config/hooks';
import { AdminMenu, EntityMenu, InitialValuesAuth } from '@/interfaces/auth';
import { isEqual } from 'lodash';
import { logout } from '@/features/auth/authThunks';
import InfoModal from './InfoModal';

const SystemTheme = extendTheme({
    colorSchemes: {
        light: true, dark: true
    },
    colorSchemeSelector: 'class',
    breakpoints: {
        values: {
            xs: 0,
            sm: 600,
            md: 900,
            lg: 1200,
            xl: 1536,
        },
    }
});

export default function CloeAppProvider({ children }: { children: ReactNode }) {
    const router = useRouter();
    const pathname = usePathname()
    const auth = useAppSelector((state) => state.auth);
    const dispatch = useAppDispatch();
    const [loading, setLoading] = useState<boolean>(false);
    const [navigation, setNavigation] = useState<Navigation>([]);

    const signIn = (): void => router.push('/login');

    const signOut = async () => {
        setLoading(true);
        await dispatch(logout())
        setTimeout(() => {
            setLoading(false);
        }, 100);
    };

    useEffect(() => {
        if (!isEqual(auth.user, InitialValuesAuth.user)) {
            if (auth.user.superUser && navigation.length === 0) {
                setNavigation([...EntityMenu, ...AdminMenu]);
            }

            if (['/login'].includes(pathname)) {
                router.push('/');
            }
        } else {
            const publicPaths = ['/', '/login'];
            const isPublicPath = publicPaths.includes(pathname);
            if (!isPublicPath) {
                router.push('/');
            }
        }
    }, [auth, navigation]);


    return (
        <AppProvider
            theme={SystemTheme}
            branding={{
                logo: <Logo />,
                title: 'Cloe',
                homeUrl: !isEqual(auth.user, InitialValuesAuth.user) ? '/home' : '/',
            }}
            session={!isEqual(auth.user, InitialValuesAuth.user) ? {
                user: {
                    ...auth.user,
                    // image: "https://cloemx.vtexassets.com/assets/vtex.file-manager-graphql/images/2a01aad5-0525-4ada-8f9f-343cc6181bda___aaa86b4fd72d54c5741ae533c895e45e.webp"
                }
            } : null}
            authentication={{ signIn, signOut }}
        >
            <DashboardLayout
                hideNavigation={isEqual(auth.user, InitialValuesAuth.user)}
                navigation={navigation}>
                {children}
                <Backdrop open={loading} sx={{ color: 'primary.contrastText', zIndex: 'zIndex.drawer' + 1, bgcolor: 'text.secondary' }}>
                    <CircularProgress color="inherit" />
                </Backdrop>
                <InfoModal />
                <ErrorModal />
            </DashboardLayout>
        </AppProvider>
    )
}
