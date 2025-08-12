import React, { ChangeEvent, FC, MouseEvent, useEffect, useRef, useState } from 'react';


import { Address, Branch, Collaborator, Filter, InputCustomPagination, Role, SystemValue, User } from '@/graphql/schema';
import {
    ColumnsPanelTrigger, DataGrid, FilterPanelTrigger, getGridStringOperators, GridColDef,
    GridDeleteIcon, GridFilterItem, GridFilterListIcon, GridFilterModel, GridSearchIcon, GridSortModel,
    GridTableRowsIcon, GridToolbarExport, GridViewColumnIcon, QuickFilter, QuickFilterClear, QuickFilterControl,
    QuickFilterTrigger, Toolbar, ToolbarButton
} from '@mui/x-data-grid';
import { esES } from '@mui/x-data-grid/locales';
import { Box, Grid2, IconButton, InputBase, NativeSelect, OutlinedInput, Pagination, Popover, Select, Stack, styled, Tooltip } from '@mui/material';
import _ from 'lodash';
import { useAppDispatch, useAppSelector } from '@/config/hooks';
import { openErrorModal } from '@/features/alert/errorAlertSlice';
import ManageSearchIcon from '@mui/icons-material/ManageSearch';
import Badge from '@mui/material/Badge';
import MenuItem from '@mui/material/MenuItem';
import Divider from '@mui/material/Divider';
import TextField from '@mui/material/TextField';
import InputAdornment from '@mui/material/InputAdornment';
import Typography from '@mui/material/Typography';
import { AdvancedSearchColumns, mapToCustomFilters } from '@/interfaces/customPagination';
import { openInfoModal } from '@/features/alert/infoAlertSlice';

export interface CustomDataGridProps {
    columns: GridColDef[];
    loading: boolean;
    list: Array<Address | Branch | Collaborator | Role | SystemValue | User>;
    customPagination: InputCustomPagination;
    setCustomPagination: (pagination: any) => void;
    isPopover?: boolean;
    type?: string;
    size?: number;
}
type OwnerState = {
    expanded: boolean;
};

const StyledQuickFilter = styled(QuickFilter)({
    display: 'grid',
    alignItems: 'center',
});

const StyledToolbarButton = styled(ToolbarButton)<{ ownerState: OwnerState }>(
    ({ theme, ownerState }) => ({
        gridArea: '1 / 1',
        width: 'min-content',
        height: 'min-content',
        zIndex: 1,
        opacity: ownerState.expanded ? 0 : 1,
        pointerEvents: ownerState.expanded ? 'none' : 'auto',
        transition: theme.transitions.create(['opacity']),
    }),
);

const StyledTextField = styled(TextField)<{
    ownerState: OwnerState;
}>(({ theme, ownerState }) => ({
    gridArea: '1 / 1',
    overflowX: 'clip',
    width: ownerState.expanded ? 260 : 'var(--trigger-width)',
    opacity: ownerState.expanded ? 1 : 0,
    transition: theme.transitions.create(['width', 'opacity']),
}));

const BootstrapInput = styled(InputBase)(({ theme }) => ({
    'label + &': {
        marginTop: theme.spacing(3),
    },
    '& .MuiInputBase-input': {
        borderRadius: 4,
        position: 'relative',
        backgroundColor: theme.palette.background.paper,
        border: '1px solid #ced4da',
        fontSize: 16,
        padding: '10px 26px 10px 12px',
        transition: theme.transitions.create(['border-color', 'box-shadow']),
        // Use the system font instead of the default Roboto font.
        fontFamily: [
            '-apple-system',
            'BlinkMacSystemFont',
            '"Segoe UI"',
            'Roboto',
            '"Helvetica Neue"',
            'Arial',
            'sans-serif',
            '"Apple Color Emoji"',
            '"Segoe UI Emoji"',
            '"Segoe UI Symbol"',
        ].join(','),
        '&:focus': {
            borderRadius: 4,
            borderColor: '#80bdff',
            boxShadow: '0 0 0 0.2rem rgba(0,123,255,.25)',
        },
    },
}));

const InitialAdvancedFilter: Filter = {
    field: '',
    operator: '',
    value: ''
};

interface IFilters extends Filter {
    id: string;
}

const CustomDataGrid: FC<CustomDataGridProps> = (props: CustomDataGridProps) => {
    const [anchorEl, setAnchorEl] = useState<HTMLElement | null>(null);
    const [screenSize, setScreenSize] = useState(windowSize());
    const [item, setItem] = useState<String>("");
    const dispatch = useAppDispatch();
    // const [openExport, setOpenExport] = useState(false);
    const [advancedSearch, setAdvancedSearch] = useState(false);
    // const triggerRef = useRef<HTMLButtonElement>(null);
    const [advancedFilter, setAdvancedFilter] = useState<Filter>(InitialAdvancedFilter);
    const [filters, setFilters] = useState<Array<IFilters>>([])
    const { infoAlert } = useAppSelector((state) => state);

    const isPopover: boolean =
        props.isPopover !== undefined
            ? props.isPopover === null
                ? true
                : props.isPopover
            : false;
    const size: number = !_.isNil(props.size) ? props.size : 0.8;

    /** Function used to obtain screen size */
    function windowSize(): any {
        const { innerWidth, innerHeight } = window;
        return { innerWidth, innerHeight };
    }
    /** End */

    /** Layout used to indicate that there are no records to display in the table */
    const StyledGridOverlay = styled("div")(({ theme }) => ({
        display: "flex",
        flexDirection: "column",
        alignItems: "center",
        justifyContent: "center",
        height: "100%",
        "& .ant-empty-img-1": {
            fill: theme.palette.mode === "light" ? "#aeb8c2" : "#262626",
        },
        "& .ant-empty-img-2": {
            fill: theme.palette.mode === "light" ? "#f5f5f7" : "#595959",
        },
        "& .ant-empty-img-3": {
            fill: theme.palette.mode === "light" ? "#dce0e6" : "#434343",
        },
        "& .ant-empty-img-4": {
            fill: theme.palette.mode === "light" ? "#fff" : "#1c1c1c",
        },
        "& .ant-empty-img-5": {
            fillOpacity: theme.palette.mode === "light" ? "0.8" : "0.08",
            fill: theme.palette.mode === "light" ? "#342323bf" : "#fff",
        },
    }));

    function CustomNoRowsOverlay() {
        return (
            <StyledGridOverlay>
                <svg
                    width="120"
                    height="100"
                    viewBox="0 0 184 152"
                    aria-hidden
                    focusable="false"
                >
                    <g fill="none" fillRule="evenodd">
                        <g transform="translate(24 31.67)">
                            <ellipse
                                className="ant-empty-img-5"
                                cx="67.797"
                                cy="106.89"
                                rx="67.797"
                                ry="12.668"
                            />
                            <path
                                className="ant-empty-img-1"
                                d="M122.034 69.674L98.109 40.229c-1.148-1.386-2.826-2.225-4.593-2.225h-51.44c-1.766 0-3.444.839-4.592 2.225L13.56 69.674v15.383h108.475V69.674z"
                            />
                            <path
                                className="ant-empty-img-2"
                                d="M33.83 0h67.933a4 4 0 0 1 4 4v93.344a4 4 0 0 1-4 4H33.83a4 4 0 0 1-4-4V4a4 4 0 0 1 4-4z"
                            />
                            <path
                                className="ant-empty-img-3"
                                d="M42.678 9.953h50.237a2 2 0 0 1 2 2V36.91a2 2 0 0 1-2 2H42.678a2 2 0 0 1-2-2V11.953a2 2 0 0 1 2-2zM42.94 49.767h49.713a2.262 2.262 0 1 1 0 4.524H42.94a2.262 2.262 0 0 1 0-4.524zM42.94 61.53h49.713a2.262 2.262 0 1 1 0 4.525H42.94a2.262 2.262 0 0 1 0-4.525zM121.813 105.032c-.775 3.071-3.497 5.36-6.735 5.36H20.515c-3.238 0-5.96-2.29-6.734-5.36a7.309 7.309 0 0 1-.222-1.79V69.675h26.318c2.907 0 5.25 2.448 5.25 5.42v.04c0 2.971 2.37 5.37 5.277 5.37h34.785c2.907 0 5.277-2.421 5.277-5.393V75.1c0-2.972 2.343-5.426 5.25-5.426h26.318v33.569c0 .617-.077 1.216-.221 1.789z"
                            />
                        </g>
                        <path
                            className="ant-empty-img-3"
                            d="M149.121 33.292l-6.83 2.65a1 1 0 0 1-1.317-1.23l1.937-6.207c-2.589-2.944-4.109-6.534-4.109-10.408C138.802 8.102 148.92 0 161.402 0 173.881 0 184 8.102 184 18.097c0 9.995-10.118 18.097-22.599 18.097-4.528 0-8.744-1.066-12.28-2.902z"
                        />
                        <g className="ant-empty-img-4" transform="translate(149.65 15.383)">
                            <ellipse cx="20.654" cy="3.167" rx="2.849" ry="2.815" />
                            <path d="M5.698 5.63H0L2.898.704zM9.259.704h4.985V5.63H9.259z" />
                        </g>
                    </g>
                </svg>
                <Box sx={{ mt: 1 }}>{"No se encontraron registros"}</Box>
            </StyledGridOverlay>
        );
    }
    /** End */

    /** Method used to process the filters of the table, and to be able to use the potential of the Backend developed */
    const Filters = (e: GridFilterModel): void => {
        const filters: Array<Filter> = [];
        const pagination = props.customPagination;
        if (e.items.length > 0) {
            const init: GridFilterItem[] = e.items;
            init.filter((filterItem: GridFilterItem) => !_.isEmpty(filterItem.value)).map((filterItem: GridFilterItem) => {
                let operator: string = '';
                switch (filterItem.operator) {
                    case "=":
                    case "equals":
                    case "exact":
                    case "is":
                        operator = "equals";
                        break;
                    case "contains":
                        operator = "contains";
                        break;
                    case ">":
                    case "gt":
                        operator = "gt";
                        break;
                    case ">=":
                    case "gte":
                        operator = "gte";
                        break;
                    case "<":
                    case "lt":
                        operator = "lt";
                        break;
                    case "<=":
                    case "lte":
                        operator = "lte";
                        break;
                    case "startsWith":
                        operator = "startWith";
                        break;
                    case "endsWith":
                        operator = "endWith";
                        break;
                    case "isEmpty":
                        operator = "isNull";
                        break;
                    case "isNotEmpty":
                        operator = "isNotNull";
                    case "!=":
                    case "distinct":
                        operator = "notEquals";
                        break;
                    case "isAnyOf":
                        operator = filterItem.operator;
                        break;
                    default:
                        break;
                }

                if (!_.isEmpty(operator)) {
                    const filter: Filter = {
                        ...filterItem,
                        operator: operator
                    };
                    filters.push(filter);
                    pagination.pageNumber = 0;
                } else {
                    dispatch(openErrorModal({
                        isModalOpen: true,
                        alert: {
                            title: 'Error de Filtro',
                            message: `El operador ${filterItem.operator} no es válido para el campo ${filterItem.field}.`
                        }
                    }));
                }
            });
        }

        pagination.filters = filters;
        props.setCustomPagination(pagination);
    };
    /** End */

    /** Method used to process and implement the paging of the table, and to be able to use the potential of the Backend developed */
    function Paginated() {
        const pagination = props.customPagination;
        return !_.isEmpty(props.list) ? (
            <Stack direction={'row'} spacing={1}>
                <Typography variant='subtitle2' color='text.secondary'>
                    {'Registros por página:'}
                </Typography>
                <NativeSelect
                    value={pagination.pageSize}
                    onChange={(event: ChangeEvent<HTMLSelectElement>) => props.setCustomPagination({
                        ...pagination,
                        pageSize: parseInt(event.target.value),
                        pageNumber: 0
                    })}
                >
                    <option value={10}>10</option>
                    <option value={25}>25</option>
                    <option value={50}>50</option>
                    <option value={100}>100</option>
                    <option value={pagination?.totalElements ?? 1}>{'Todos'}</option>
                </NativeSelect>
                <Pagination
                    count={typeof props.customPagination?.totalPages === 'number' ?
                        props.customPagination?.totalPages : 0}
                    page={typeof props.customPagination?.pageNumber === 'number' ?
                        props.customPagination?.pageNumber + 1 : 0}
                    variant='outlined'
                    color='primary'
                    onChange={(event: ChangeEvent<unknown>, value: number) => props.setCustomPagination({
                        ...pagination,
                        pageNumber: value - 1
                    })}
                />
            </Stack>
        ) : (<></>);
    }
    /** End */

    /** Method used to process and implement the order in the data of the table, and to be able to use the potential of the Backend developed */
    const Sort = (event: GridSortModel): void => {
        const pagination = props.customPagination;
        if (event.length > 0) {
            const sort = event[0];
            pagination.fieldSort = sort.field;
            pagination.sortBy = sort.sort;
        }
        props.setCustomPagination(pagination);
    };
    /** End */

    const openPopover = (event: MouseEvent<HTMLElement>): void => {
        const field = event.currentTarget.dataset.field ?? '';
        const id = event.currentTarget.parentElement?.dataset.id ?? null;
        const row: any = props.list.find((item): item is Address | Branch | Collaborator | Role | SystemValue | User => !!item && item.id === id);
        if (field !== 'actions' && field !== 'alive') {
            setItem(row[field]);
            setAnchorEl(event.currentTarget);
        }
    };

    const closePopover = (): void => setAnchorEl(null);

    const CustomToolBar: FC<any> = (prop: any) => (
        <Toolbar>
            <Tooltip title='Columnas'>
                <ColumnsPanelTrigger render={<ToolbarButton />}>
                    <GridViewColumnIcon />
                </ColumnsPanelTrigger>
            </Tooltip>

            <Tooltip title="Filtros">
                <FilterPanelTrigger
                    render={(props, state) => (
                        <ToolbarButton {...props} color="default">
                            <Badge badgeContent={state.filterCount} color="primary" variant="dot">
                                <GridFilterListIcon fontSize="small" />
                            </Badge>
                        </ToolbarButton>
                    )}
                />
            </Tooltip>

            <Divider orientation="vertical" variant="middle" flexItem sx={{ mx: 0.5 }} />

            <StyledQuickFilter>
                <QuickFilterTrigger
                    render={(triggerProps, state) => (
                        <Tooltip title="Búsqueda rapida" enterDelay={0}>
                            <StyledToolbarButton
                                {...triggerProps}
                                ownerState={{ expanded: state.expanded }}
                                color="default"
                                aria-disabled={state.expanded}
                            >
                                <GridSearchIcon fontSize="small" />
                            </StyledToolbarButton>
                        </Tooltip>
                    )}
                />
                <QuickFilterControl
                    render={({ ref, ...controlProps }, state) => (
                        <StyledTextField
                            {...controlProps}
                            ownerState={{ expanded: state.expanded }}
                            inputRef={ref}
                            aria-label="Búsqueda rapida"
                            placeholder="Búsqueda interna..."
                            size="small"
                            slotProps={{
                                input: {
                                    startAdornment: (
                                        <InputAdornment position="start">
                                            <GridSearchIcon fontSize="small" />
                                        </InputAdornment>
                                    ),
                                    endAdornment: state.value ? (
                                        <InputAdornment position="end">
                                            <QuickFilterClear
                                                edge="end"
                                                size="small"
                                                aria-label="Limpiar búsqueda"
                                                material={{ sx: { marginRight: -0.75 } }}
                                            >
                                                <GridDeleteIcon fontSize="small" />
                                            </QuickFilterClear>
                                        </InputAdornment>
                                    ) : null,
                                    ...controlProps.slotProps?.input,
                                },
                                ...controlProps.slotProps,
                            }}
                        />
                    )}
                />
            </StyledQuickFilter>
            <GridToolbarExport
                csvOptions={{
                    fileName: `${props.type ?? 'Export_data'}_${new Date()}.csv`,
                    utf8WithBom: true,
                    delimiter: ';',
                    disableToolbarButton: false
                }}
            />
            <Tooltip title={advancedSearch ? 'Ocultar Búsqueda Avanzada' : 'Mostrar Búsqueda Avanzada'}>
                <ToolbarButton
                    color={advancedSearch ? 'primary' : 'default'}
                    onClick={() => setAdvancedSearch(!advancedSearch)}
                >
                    <GridTableRowsIcon fontSize="small" />
                </ToolbarButton>
            </Tooltip>
            {/* TODO: Uncomment when necessary to customize exports */}
            {/* <Tooltip title="Export">
                <ToolbarButton
                    ref={triggerRef}
                    id="export-menu-trigger"
                    aria-controls="export-menu"
                    aria-haspopup="true"
                    aria-expanded={openExport ? 'true' : undefined}
                    onClick={(e) => {
                        console.log('Event: ', triggerRef)
                        setOpenExport(true)
                    }}
                >
                    <GridDownloadIcon fontSize="small" />
                </ToolbarButton>
            </Tooltip>

            <Menu
                id="export-menu"
                anchorEl={triggerRef.current}
                open={openExport}
                onClose={() => setOpenExport(false)}
                anchorOrigin={{ vertical: 'bottom', horizontal: 'left' }}
                transformOrigin={{ vertical: 'top', horizontal: 'left' }}
                slotProps={{
                    list: {
                        'aria-labelledby': 'export-menu-trigger',
                    },
                }}
            >
                <ExportPrint render={<MenuItem />} onClick={() => setOpenExport(false)}>
                    <GridPrintExportMenuItem />
                </ExportPrint>
                <ExportCsv render={<MenuItem />} onClick={() => setOpenExport(false)}>
                    <GridCsvExportMenuItem />
                </ExportCsv>
            </Menu> */}
        </Toolbar>
    );

    useEffect(() => {
        function handleWindowsResize(): void {
            setScreenSize(windowSize());
        }
        window.addEventListener('resize', handleWindowsResize);
        return () => window.removeEventListener('resize', handleWindowsResize);
    }, []);

    const addFilter = (): void => {
        if (_.isEmpty(advancedFilter.field) || _.isEmpty(advancedFilter.operator)) {
            dispatch(openErrorModal({
                isModalOpen: true,
                alert: {
                    title: 'Error al añadir un Filtro',
                    message: 'La columna y el operador no pueden estar vacíos.'
                }
            }))
        } else {
            const exists: boolean = filters.some((filter: IFilters) =>
                _.isEqual(filter.field, advancedFilter.field) &&
                _.isEqual(filter.operator, advancedFilter.operator) &&
                _.isEqual(filter.value?.toLocaleLowerCase(), advancedFilter.value?.toLocaleLowerCase()));

            if (exists) {
                dispatch(openInfoModal({
                    alert: {
                        ...infoAlert.alert,
                        message: 'Ya existe un filtro con los parámetros seleccionados'
                    },
                    isModalOpen: true
                }));
            } else {
                setAdvancedFilter(InitialAdvancedFilter);
                applyFilters([...filters, advancedFilter]);
            }
        }
    };

    const dropFilter = (filter: Filter): void => {
        const updateFilters: Array<Filter> = filters.filter((f: Filter) =>
            !(_.isEqual(filter.field, f.field) &&
                _.isEqual(filter.operator, f.operator) &&
                _.isEqual(filter.value?.toLocaleLowerCase(), f.value?.toLocaleLowerCase())));
        applyFilters(updateFilters);
    };

    const applyFilters = (updateFilters: Array<Filter>): void => {
        const customFilters: Array<IFilters> = updateFilters.map((filter: Filter): IFilters => {
            return {
                ...filter,
                id: `${filter.field}-${filter.operator}${!_.isEmpty(filter.value) ? `-${filter.value}` : ''}`
            }
        });
        setFilters(customFilters);
        props.setCustomPagination({
            ...props.customPagination,
            filters: mapToCustomFilters(updateFilters),
            pageNumber: 0
        });
    };

    return (
        <Box sx={{ height: screenSize.innerHeight * size, width: '100%' }}>
            <Grid2 container spacing={2} sx={{ mb: 1 }}>
                <Grid2 size={advancedSearch ? 8 : 12}>
                    <DataGrid loading={props.loading}
                        columns={props.columns}
                        rows={props.list}
                        onFilterModelChange={Filters}
                        onSortModelChange={Sort}
                        slots={{
                            toolbar: CustomToolBar,
                            pagination: Paginated,
                            noRowsOverlay: CustomNoRowsOverlay,
                            noResultsOverlay: CustomNoRowsOverlay
                        }}
                        slotProps={
                            isPopover ? {
                                cell: {
                                    onMouseEnter: openPopover,
                                    onMouseLeave: closePopover
                                }
                            } : {}
                        }
                        showToolbar
                        localeText={esES.components.MuiDataGrid.defaultProps.localeText}
                    />
                </Grid2>
                {advancedSearch && (
                    <Grid2 size={4} >
                        <Grid2 size={12} container>
                            <Grid2 size={{ sm: 4 }}>
                                <TextField
                                    id='select-column-textfield'
                                    select
                                    label='Columna'
                                    value={advancedFilter?.field ?? ''}
                                    helperText='Seleccione un columna'
                                    onChange={(e: ChangeEvent<HTMLInputElement>) => {
                                        e.preventDefault();
                                        setAdvancedFilter({ ...advancedFilter, field: e.target.value });
                                    }}
                                >
                                    {props.columns.map((column: GridColDef) => (
                                        <MenuItem key={column.field} value={column.field}>
                                            {column.headerName ?? column.field}
                                        </MenuItem>
                                    ))}
                                </TextField>
                            </Grid2>
                            <Grid2 size={{ sm: 4 }}>
                                <TextField
                                    id='select-operator-textfield'
                                    select
                                    label='Operadores'
                                    value={advancedFilter?.operator ?? ''}
                                    helperText='Seleccione un operadores'
                                    onChange={(e: ChangeEvent<HTMLInputElement>) => {
                                        e.preventDefault();
                                        setAdvancedFilter({ ...advancedFilter, operator: e.target.value });
                                    }}
                                >
                                    {getGridStringOperators().map((operator) => (
                                        <MenuItem key={operator.value} value={operator.value}>
                                            {operator.value}
                                        </MenuItem>
                                    ))}
                                </TextField>
                            </Grid2>
                            <Grid2 size={{ sm: 4 }}>
                                <OutlinedInput id='select-column-textbox'
                                    type='text'
                                    placeholder='Valor de busqueda'
                                    value={advancedFilter.value ?? ''}
                                    endAdornment={
                                        <InputAdornment position="end">
                                            <IconButton aria-label='advanced-search'
                                                onClick={() => addFilter()}
                                                disabled={_.isEmpty(advancedFilter.field) || _.isEmpty(advancedFilter.operator)}
                                                children={<ManageSearchIcon />}
                                            />
                                        </InputAdornment>
                                    }
                                    onChange={(e: ChangeEvent<HTMLInputElement>) => {
                                        e.preventDefault();
                                        setAdvancedFilter({ ...advancedFilter, value: e.target.value })
                                    }}
                                />
                            </Grid2>
                        </Grid2>
                        <Grid2 size={12} container>
                            <DataGrid columns={AdvancedSearchColumns(dropFilter)} rows={filters} />
                        </Grid2>
                    </Grid2>
                )}
            </Grid2>

            <Popover sx={{ pointerEvents: 'none' }}
                open={Boolean(anchorEl)}
                anchorEl={anchorEl}
                anchorOrigin={{ vertical: "bottom", horizontal: "left" }}
                transformOrigin={{ vertical: "top", horizontal: "left" }}
                onClose={closePopover}
                disableRestoreFocus
            >
                <Typography sx={{ p: 1 }}>{item}</Typography>
            </Popover>
        </Box>
    );
};

export default CustomDataGrid;