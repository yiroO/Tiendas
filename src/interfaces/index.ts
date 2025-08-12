export interface IBaseEntity {
    id: string;
    alive?: boolean;
    createdBy?: string;
    createdDate?: string;
    lastModifiedBy?: string;
    lastModifiedDate?: string;
}

export interface IBaseResponse {
    title: string;
    message: string;
}

export interface IAlert extends IBaseResponse {
    body?: string;
}

export const InitialErrorAlertValues: IAlert = {
    title: "Error",
    message: "<<<< INTERNAL ERROR >>>>"
};

export const InitialInformativeAlertValues: IBaseResponse = {
    title: 'Información',
    message: '(¡) INITIAL INFORMATIVE (!)'
};
export interface IErrorModal {
    alert: IAlert;
    isModalOpen: boolean;
}

export interface IInformativeModal {
    alert: IBaseResponse;
    isModalOpen: boolean;
}

export const InitialErrorModalValues: IErrorModal = {
    alert: InitialErrorAlertValues,
    isModalOpen: false
};

export const InitialInformativeModalValues: IInformativeModal = {
    alert: InitialInformativeAlertValues,
    isModalOpen: false
};