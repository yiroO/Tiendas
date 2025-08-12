import { IBaseEntity } from ".";
import { IAddress } from "./address";

export interface IBranch extends IBaseEntity {
    costCenter: string;
    manager: string;
    attention: string;
    recipient?: string;
    phoneNumber?: string;
    email?: string;
    address?: IAddress;
}