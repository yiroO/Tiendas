import { from, HttpLink } from "@apollo/client";
import { ApolloClient, InMemoryCache } from "@apollo/experimental-nextjs-app-support";
import { setContext } from '@apollo/client/link/context';
import Store from "./Store";


const httpLink = new HttpLink({
    uri: 'http://localhost:3224/graphql',
    fetch
});

const authLink = setContext((_, { headers }) => {
    const token = Store.getState().auth.token;
    return {
        headers: {
            ...headers,
            authorization: token !== '' ? `Bearer ${token}` : null
        }
    };
});

const client = new ApolloClient({
    devtools: {
        enabled: true,
        name: 'System for Managing Guides.'
    },
    defaultOptions: {
        watchQuery: {
            fetchPolicy: 'cache-and-network',
        },
    },
    cache: new InMemoryCache(),
    link: from([authLink, httpLink])
});

export default client;