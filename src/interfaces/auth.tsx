import { Navigation } from "@toolpad/core";
import { InitialValuesIUser } from "./user";
import GroupIcon from '@mui/icons-material/Group';
import StoreIcon from '@mui/icons-material/Store';
import DashboardIcon from '@mui/icons-material/Dashboard';
import MyLocationIcon from '@mui/icons-material/MyLocation';
import PeopleOutlineIcon from '@mui/icons-material/PeopleOutline';
import SettingsSuggestIcon from '@mui/icons-material/SettingsSuggest';
import { Auth, AuthRequest } from "@/graphql/schema";

export const InitialValuesAuth: Auth = {
    user: InitialValuesIUser,
    token: ""
};

export const InitialValuesLoginForm: AuthRequest = {
    user: "",
    password: ""
};

export const BasicMenu: Navigation = [];

export const EntityMenu: Navigation = [
    {
        kind: 'header',
        title: 'Menú de entidades'
    },
    {
        segment: 'entity/Collaborator',
        title: 'Colaboradores',
        icon: <GroupIcon />,
    },
    {
        segment: 'entity/Address',
        title: 'Direcciones',
        icon: <MyLocationIcon />,
    },
    {
        segment: 'entity/Rol',
        title: 'Roles',
        icon: <DashboardIcon />,
    },
    {
        segment: 'entity/Branch',
        title: 'Sucursales',
        icon: <StoreIcon />,
    },
    {
        segment: 'entity/user',
        title: 'Usuarios',
        icon: <PeopleOutlineIcon />,
    },
    {
        segment: 'entity/SystemValue',
        title: 'Valores del Sistema',
        icon: <SettingsSuggestIcon />,
    },
    {
        kind: 'divider',
    },
];

export const AdminMenu: Navigation = [
    {
        kind: 'header',
        title: 'Panel administrativo'
    },
];