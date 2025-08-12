import errorModalReducer, { persistErrorModalConfig } from "@/features/alert/errorAlertSlice";
import infoModalReducer, { persistInfoModalConfig } from "@/features/alert/infoAlertSlice";
import authReducer, { persistAuthConfig } from "@/features/auth/authSlice";
import { configureStore } from "@reduxjs/toolkit";
import { persistReducer, persistStore } from "redux-persist";

export const Store = configureStore({
    reducer: {
        auth: persistReducer<ReturnType<typeof authReducer>>(
            persistAuthConfig,
            authReducer
        ),
        errorAlert: persistReducer<ReturnType<typeof errorModalReducer>>(
            persistErrorModalConfig,
            errorModalReducer
        ),
        infoAlert: persistReducer<ReturnType<typeof infoModalReducer>>(
            persistInfoModalConfig,
            infoModalReducer
        ),
    },
    middleware: (defaultMiddleware) => defaultMiddleware({ serializableCheck: false }),
});

export type RootState = ReturnType<typeof Store.getState>;
export type AppDispatch = typeof Store.dispatch;
export const persistor = persistStore(Store);

export default Store;