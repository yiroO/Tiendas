import { IBaseEntity } from ".";

export interface IAddress extends IBaseEntity {
    street: string;
    exteriorNumber: string;
    interiorNumber: string;
    colony: string;
    municipalityOrDelegation: string;
    city: string;
    state: string;
    country: string;
    zipCode: string;
    reference?: string;
}