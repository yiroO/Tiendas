package com.cloe.courier.controller;

import com.cloe.courier.mapper.CustomPaginationMapper;
import com.cloe.courier.mapper.SystemValueMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.CustomPaginationDTO;
import com.cloe.courier.model.dto.SystemValueDTO;
import com.cloe.courier.model.entity.SystemValue;
import com.cloe.courier.model.enums.SystemValueTypes;
import com.cloe.courier.service.SystemValueService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Objects;
import java.util.Optional;

@Slf4j
@Controller
@CrossOrigin(origins = "*")
public class SystemValueController {

    @Autowired
    private SystemValueService service;

    @MutationMapping
    @PreAuthorize("hasPermission('SYSTEM_VALUES', 'ADD')")
    public BaseResponse saveSystemValue(@Argument(name = "systemValue") SystemValueDTO systemValue) {
        BaseResponse response = systemValue.isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }

        Optional<SystemValue> optSystemValue = service.findByTypeAndValue(SystemValueTypes.findByString(systemValue.getType()), systemValue.getValue());
        return optSystemValue.map(value -> new BaseResponse("ERROR",
                        String.format("Ya existe un registro con el tipo: '%s' y valor: %s", value.getType(),
                                value.getValue()), null))
                .orElseGet(() -> service.save(SystemValueMapper.INSTANCE.toEntity(systemValue)));

    }

    @MutationMapping
    @PreAuthorize("hasPermission('SYSTEM_VALUES', 'EDIT')")
    public BaseResponse updateSystemValue(@Argument(name = "systemValue") SystemValueDTO systemValue) {
        BaseResponse response = systemValue.isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }

        Optional<SystemValue> optSystemValue = service.findById(systemValue.getId());
        if (optSystemValue.isEmpty()) {
            return new BaseResponse("ERROR", "No se encontró ningún registro con el ID: " + systemValue.getId(), null);
        }

        optSystemValue = service.findByTypeAndValue(SystemValueTypes.findByString(systemValue.getType()), systemValue.getValue());
        return optSystemValue.filter(value -> !Objects.equals(value.getId(), systemValue.getId()))
                .map(value -> new BaseResponse("ERROR",
                        String.format("Ya existe un registro con el tipo: '%s' y valor: %s", value.getType(),
                                value.getValue()), null))
                .orElseGet(() -> service.save(SystemValueMapper.INSTANCE.toEntity(systemValue)));
    }

    @QueryMapping
    @PreAuthorize("hasPermission('SYSTEM_VALUES', 'VIEW')")
    public CustomPaginationDTO findSystemValueByCustomPagination(@Argument(name = "customPagination") CustomPaginationDTO customPagination) {
        customPagination.initializeDefaults();
        CustomPagination customPag = service.findByCustomPagination(CustomPaginationMapper.INSTANCE.toEntity(customPagination));
        return CustomPaginationMapper.INSTANCE.toDTO(customPag);
    }


    @QueryMapping
    @PreAuthorize("hasPermission('SYSTEM_VALUES', 'VIEW')")
    public BaseResponse findSystemValueById(@Argument Long id) {
        Optional<SystemValue> optSystemValue = service.findById(id);
        return optSystemValue.map(systemValue ->
                new BaseResponse("OK", null, SystemValueMapper.INSTANCE.toDTO(systemValue)))
                .orElseGet(() -> new BaseResponse("ERROR", "No se encontró ningún registro con el ID: " + id, null));
    }
}
