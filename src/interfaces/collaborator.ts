import { IBaseEntity } from ".";
import { IAddress } from "./address";

export interface ICollaborator extends IBaseEntity {
    name: string;
    firstSurname: string;
    secondSurname?: string;
    birthdate?: string;
    phoneNumber?: string;
    email?: string;
    address?: IAddress;
}