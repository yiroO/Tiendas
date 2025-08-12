import { CustomPaginationAddress, CustomPaginationBranch, CustomPaginationCollaborator, CustomPaginationRole, CustomPaginationSystemValue, CustomPaginationUser } from '@/graphql/schema';
import { Filter, InputCustomPagination } from "@/graphql/schema";
import { DeleteForever } from '@mui/icons-material';
import { red } from '@mui/material/colors';
import { GridActionsCellItem, GridActionsCellItemProps, GridColDef, GridDeleteForeverIcon, GridRowParams } from '@mui/x-data-grid';
import { Maybe } from 'graphql/jsutils/Maybe';
import React, { ReactElement } from "react";

export const InitialCustomPagination: InputCustomPagination = {
    fieldSort: 'id',
    filters: [],
    pageNumber: 0,
    pageSize: 25,
    sortBy: 'DESC',
    totalElements: undefined,
    totalPages: undefined
};

export const mapToCustomFilters = (filters: Maybe<Maybe<Filter>[]>) => {
    if (!filters) return [];
    const list = filters
        .filter((filter): filter is Filter => !!filter)
        .map((filter: Filter) => {
            return {
                field: filter.field,
                operator: filter.operator,
                value: filter.value
            };
        });
    return list;
}

export const mapToCustomPagination = (pagination: CustomPaginationAddress | CustomPaginationBranch | CustomPaginationCollaborator |
    CustomPaginationRole | CustomPaginationSystemValue | CustomPaginationUser): InputCustomPagination => {
    const {
        fieldSort,
        filters,
        pageNumber,
        pageSize,
        sortBy,
        totalElements,
        totalPages
    } = pagination;
    const cleanFilters = mapToCustomFilters(filters);
    return { fieldSort, filters: cleanFilters, pageNumber, pageSize, sortBy, totalElements, totalPages };
};

export const AdvancedSearchColumns = (dropFilter: (filter: Filter) => void): GridColDef[] => [
    {
        field: 'field',
        headerName: 'Columna',
        flex: 1,
        editable: false,
        type: 'string'
    },
    {
        field: 'operator',
        headerName: 'Operador',
        flex: 1,
        editable: false,
        type: 'string'
    },
    {
        field: 'value',
        headerName: 'Valor',
        flex: 1,
        editable: false,
        type: 'string'
    },
    {
        field: 'actions',
        type: 'actions',
        headerName: 'Acciones',
        cellClassName: 'actions',
        flex: 1,
        getActions: (params: GridRowParams): ReactElement<GridActionsCellItemProps>[] => [
            <GridActionsCellItem
                key={`${params.row.type}-delete`}
                icon={<DeleteForever sx={{ color: red.A700 }} />}
                label='Eliminar'
                onClick={() => dropFilter(params.row as Filter)}
            />
        ]
    }
];