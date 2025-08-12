import React from "react";
import { RoleAccess, SystemValue } from "@/graphql/schema";
import { GridActionsCellItem, GridActionsCellItemProps, GridColDef, GridRowParams } from "@mui/x-data-grid";
import VisibilityIcon from '@mui/icons-material/Visibility';
import ModeEditIcon from '@mui/icons-material/ModeEdit';
import { blue, grey, lightBlue } from "@mui/material/colors";
import CheckCircleIcon from '@mui/icons-material/CheckCircle';
import HighlightOffIcon from '@mui/icons-material/HighlightOff';
import ChangeCircleIcon from '@mui/icons-material/ChangeCircle';
import { isoFormatDate } from "@/components/base/BaseEntity";
import { AppRouterInstance } from "next/dist/shared/lib/app-router-context.shared-runtime";

const moduleName = 'SYSTEM_VALUES';

export const InitialValuesISystemValue: SystemValue = {
    id: "",
    showValue: "",
    type: "",
    value: ""
};

type IAccessLevel = {
    isSuperUser: boolean;
    roleAccess: Array<RoleAccess>;
}

const hasPermission = (accessLevel: IAccessLevel, permission: string) => accessLevel.isSuperUser ||
    accessLevel.roleAccess.some((role: RoleAccess) => role.module === moduleName && role.permissions.includes(permission));

export const SystemValuesColumns = (accessLevel: IAccessLevel, router: AppRouterInstance, changeAlive: (id: number, alive: boolean) => void): GridColDef[] => [
    {
        field: "id",
        headerName: "ID",
        flex: 1,
        editable: false,
        type: "string"
    },
    {
        field: "type",
        headerName: "Tipo",
        flex: 1,
        editable: false,
        type: "string"
    },
    {
        field: "value",
        headerName: "Valor",
        flex: 1,
        editable: false,
        type: "string"
    },
    {
        field: "showValue",
        headerName: "Etiqueta",
        flex: 1,
        editable: false,
        type: "string"
    },
    {
        field: "createdDate",
        headerName: "Fecha de creación",
        flex: 1,
        editable: false,
        type: "string",
        valueGetter: (createdDate: string) => isoFormatDate(createdDate)
    },
    {
        field: "alive",
        headerName: "Activo",
        flex: 1,
        editable: false,
        type: "boolean",
        valueGetter: (alive: boolean) => alive ? <CheckCircleIcon sx={{ color: blue.A700 }} /> :
            <HighlightOffIcon sx={{ color: grey[500] }} />
    },
    {
        field: "actions",
        type: "actions",
        headerName: "Acciones",
        cellClassName: "actions",
        flex: 1,
        getActions: (params: GridRowParams) => {
            const canView: boolean = hasPermission(accessLevel, 'VIEW');
            const canEdit: boolean = hasPermission(accessLevel, 'EDIT');
            const canDisable: boolean = hasPermission(accessLevel, 'DISABLE');
            const actions: React.ReactElement<GridActionsCellItemProps>[] = [];

            if (canView) {
                actions.push(
                    <GridActionsCellItem
                        key={`${params.id}-detail`}
                        icon={<VisibilityIcon sx={{ color: lightBlue.A700 }} />}
                        label="Ver"
                        onClick={() => router.push(`/entity/SystemValue/${params.id}`)}
                        showInMenu
                    />
                );
            }

            if (canEdit) {
                actions.push(
                    <GridActionsCellItem
                        key={`${params.id}-edit`}
                        icon={<ModeEditIcon sx={{ color: lightBlue.A700 }} />}
                        label="Editar"
                        onClick={() => router.push(`/entity/SystemValue/${params.id}/edit`)}
                        showInMenu
                    />
                );
            }

            if (canDisable) {
                actions.push(
                    <GridActionsCellItem
                        key={`${params.id}-disable`}
                        icon={params.row.alive ? <ChangeCircleIcon sx={{ color: grey[500] }} /> :
                            <ChangeCircleIcon sx={{ color: blue.A700 }} />}
                        label="Deshabilitar"
                        onClick={() => {
                            changeAlive(params.row.id, !params.row.alive);
                        }}
                        showInMenu
                    />
                );
            }

            return actions;
        }
    }
];