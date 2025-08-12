package com.cloe.courier.controller;

import com.cloe.courier.mapper.CustomPaginationMapper;
import com.cloe.courier.mapper.RoleMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.CustomPaginationDTO;
import com.cloe.courier.model.dto.RoleDTO;
import com.cloe.courier.model.entity.Role;
import com.cloe.courier.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Controller
@CrossOrigin(origins = "*")
public class RoleController {

    @Autowired
    private RoleService service;

    @MutationMapping
    @PreAuthorize("hasPermission('ROLES', 'ADD')")
    public BaseResponse saveRole(@Argument(name = "role") RoleDTO role) {
        BaseResponse response = this.validate(role, false);
        if (response != null) {
            return response;
        }
        return service.save(RoleMapper.INSTANCE.toEntity(role));
    }

    @MutationMapping
    @PreAuthorize("hasPermission('ROLES', 'EDIT')")
    public BaseResponse updateRole(@Argument(name = "role") RoleDTO role) {
        BaseResponse response = this.validate(role, true);
        if (response != null) {
            return response;
        }
        return service.save(RoleMapper.INSTANCE.toEntity(role));
    }

    @QueryMapping
    @PreAuthorize("hasPermission('ROLES', 'VIEW')")
    public CustomPaginationDTO findRoleByCustomPagination(@Argument(name = "customPagination") CustomPaginationDTO customPagination) {
        customPagination.initializeDefaults();
        CustomPagination customPag = service.findByCustomPagination(CustomPaginationMapper.INSTANCE.toEntity(customPagination));
        return CustomPaginationMapper.INSTANCE.toDTO(customPag);
    }

    @QueryMapping
    @PreAuthorize("hasPermission('ROLES', 'VIEW')")
    public BaseResponse findRoleById(@Argument Long id) {
        Optional<Role> optRole = service.findById(id);
        return optRole.map(role ->
                        new BaseResponse("OK", null, RoleMapper.INSTANCE.toDTO(role)))
                .orElseGet(() -> new BaseResponse("ERROR", "No se encontró ningún registro con el ID: " + id, null));
    }

    private BaseResponse validate(RoleDTO role, boolean isUpdate) {
        List<String> duplicate = new ArrayList<>();

        BaseResponse response = role.isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }

        if (isUpdate) {
            Optional<Role> optRole = service.findById(role.getId());
            if (optRole.isEmpty()) {
                return new BaseResponse("ERROR", "El Rol no existe", role.getName());
            }
        }

        Optional<Role> optRole = service.findByName(role.getName());
        if (optRole.isPresent() && (!isUpdate || !Objects.equals(optRole.get().getId(), role.getId()))) {
            return new BaseResponse("ERROR", "El Rol ya existe", role.getName());
        }

        role.getAccesses().forEach(access -> {
            Optional<Role> optDpRole = service.findByNameAndRoleAccessModule(role.getName(), access.getModule());
            if (optDpRole.isPresent() && (!isUpdate || !Objects.equals(optDpRole.get().getId(), role.getId()))) {
                duplicate.add(access.getModule());
            }
        });

        if (!duplicate.isEmpty()) {
            return new BaseResponse("ERROR", "Se han detectado registros duplicados",
                    String.join(", ", duplicate));
        }

        response = this.validatingDuplicates(role);
        if (response.getTitle().equals("ERROR")) {
            return response;
        }

        return null;
    }

    private BaseResponse validatingDuplicates(RoleDTO role) {
        List<String> duplicate = new ArrayList<>();
        Map<String, Long> duplicateCounts = role.getAccesses().stream()
                .collect(Collectors.groupingBy(RoleDTO.RoleAccessDTO::getModule, Collectors.counting()));
        duplicateCounts.forEach((module, count) -> {
            if (count > 1) {
                duplicate.add(module);
            }
        });
        return !duplicate.isEmpty() ? new BaseResponse("ERROR", "Existen módulos duplicados en la solicitud.",
                String.join(", ", duplicate)) :
                new BaseResponse("OK", null, null);
    }
}
