import { InitialValuesAuth as initialState } from '@/interfaces/auth';
import { createSlice, PayloadAction } from '@reduxjs/toolkit'
import storage from 'redux-persist/lib/storage';
import { Auth } from "@/graphql/schema";

const AuthSlice = createSlice({
    name: 'auth',
    initialState,
    reducers: {
        setAuth: (state, action: PayloadAction<Auth>) => {
            state.user = action.payload.user;
            state.token = action.payload.token;
        },
        clearAuth: (state) => {
            state.token = '';
            state.user = initialState.user;
        }
    }
});

export const persistAuthConfig = {
    key: 'auth',
    storage,
    whitelist: ['user', 'token']
};

export const {
    setAuth,
    clearAuth
} = AuthSlice.actions;
export default AuthSlice.reducer;