import { InitialInformativeModalValues as initialState, IInformativeModal } from './../../interfaces/index';
import { createSlice, PayloadAction } from "@reduxjs/toolkit";
import storage from 'redux-persist/lib/storage';

const InformativeModalSlice = createSlice({
    name: 'infoModal',
    initialState,
    reducers: {
        openInfoModal: (state, action: PayloadAction<IInformativeModal>) => {
            state.alert = action.payload.alert;
            state.isModalOpen = action.payload.isModalOpen;
        },
        closeInfoModal: (state) => {
            state.alert = initialState.alert;
            state.isModalOpen = initialState.isModalOpen;
        }
    }
});

export const persistInfoModalConfig = {
    key: 'infoModal',
    storage,
    whiteList: ['infoModal']
};

export const {
    openInfoModal,
    closeInfoModal
} = InformativeModalSlice.actions;

export default InformativeModalSlice.reducer;