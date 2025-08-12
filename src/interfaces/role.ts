import { IBaseEntity } from ".";

export interface IRoleAccess extends IBaseEntity {
    module: string;
    permissions: string[];
}

export interface IRole extends IBaseEntity {
    name: string;
    description: string;
    accesses: IRoleAccess[];
}