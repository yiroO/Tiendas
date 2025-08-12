import { IErrorModal, InitialErrorModalValues as initialState } from '../../interfaces/index';
import { createSlice, PayloadAction } from "@reduxjs/toolkit";
import storage from 'redux-persist/lib/storage';

const ErrorModalSlice = createSlice({
    name: 'errorModal',
    initialState,
    reducers: {
        openErrorModal: (state, action: PayloadAction<IErrorModal>) => {
            state.alert = action.payload.alert;
            state.isModalOpen = action.payload.isModalOpen;
        },
        closeErrorModal: (state) => {
            state.alert = initialState.alert;
            state.isModalOpen = false;
        }
    }
});

export const persistErrorModalConfig = {
    key: 'errorModal',
    storage,
    whitelist: ['errorModal']
};

export const {
    openErrorModal,
    closeErrorModal
} = ErrorModalSlice.actions;

export default ErrorModalSlice.reducer;