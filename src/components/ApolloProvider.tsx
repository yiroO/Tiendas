"use client";

import React, { ReactNode } from 'react'
import client from '@/config/apollo'
import { ApolloNextAppProvider } from '@apollo/experimental-nextjs-app-support'

export default function ApolloProvider({ children }: { children: ReactNode }) {
    return <ApolloNextAppProvider makeClient={() => client}>{children}</ApolloNextAppProvider>;
}
