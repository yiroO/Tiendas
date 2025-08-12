import { createAsyncThunk } from "@reduxjs/toolkit";
import { clearAuth, setAuth } from "./authSlice";
import { Auth } from "@/graphql/schema";

export const setSession = createAsyncThunk('auth/login', async (data: Auth, { dispatch }) => {
    try {
        dispatch(setAuth(data));
    } catch (e) {
        console.error('[AuthThunks] setSession (error): ', e);
    }
});

export const logout = createAsyncThunk('auth/logout', async (_, { dispatch }) => {
    try {
        dispatch(clearAuth());
    } catch (e) {
        console.error('[AuthThunks] logout (error): ', e);
    }
});