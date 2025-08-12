'use client';

import { persistor, Store } from '@/config/Store';
import React, { ReactNode } from 'react'
import { Provider } from 'react-redux';
import { PersistGate } from 'redux-persist/integration/react';

export default function ReduxProvider({ children }: { children: ReactNode }) {
    return (
        <Provider store={Store}>
            <PersistGate persistor={persistor}>
                {children}
            </PersistGate>
        </Provider>
    )
}
