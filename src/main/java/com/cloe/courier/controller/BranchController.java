package com.cloe.courier.controller;

import com.cloe.courier.mapper.BranchMapper;
import com.cloe.courier.mapper.CustomPaginationMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.BranchDTO;
import com.cloe.courier.model.dto.CustomPaginationDTO;
import com.cloe.courier.model.entity.Branch;
import com.cloe.courier.model.entity.User;
import com.cloe.courier.service.BranchService;
import com.cloe.courier.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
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
public class BranchController {

    @Autowired
    private BranchService service;

    @Autowired
    private UserService userService;

    @MutationMapping
    @PreAuthorize("hasPermission('BRANCHES', 'ADD')")
    public BaseResponse saveBranch(@Argument(name = "branch") BranchDTO branch) {
        BaseResponse response = this.validate(branch, false);
        if (response != null) {
            return response;
        }
        return service.save(BranchMapper.INSTANCE.toEntity(branch));
    }

    @MutationMapping
    @PreAuthorize("hasPermission('BRANCHES', 'EDIT')")
    public BaseResponse updateBranch(@Argument(name = "branch") BranchDTO branch) {
        BaseResponse response = this.validate(branch, true);
        if (response != null) {
            return response;
        }
        return service.save(BranchMapper.INSTANCE.toEntity(branch));
    }

    @QueryMapping
    @PreAuthorize("hasPermission('BRANCHES', 'VIEW')")
    public BaseResponse findBranchById(@Argument Long id) {
        Optional<Branch> optBranch = service.findById(id);
        return optBranch.map(branch ->
                new BaseResponse("OK", null, BranchMapper.INSTANCE.toDTO(branch)))
               .orElseGet(() ->
                        new BaseResponse("ERROR", "No se encontró ningún registro con el ID: " + id, null));
    }

    @QueryMapping
    @PreAuthorize("hasPermission('BRANCHES', 'VIEW')")
    public BaseResponse findBranchByCostCenter(@Argument String costCenter) {
        Optional<Branch> optBranch = service.findByCostCenter(costCenter);
        return optBranch.map(branch ->
                        new BaseResponse("OK", null, BranchMapper.INSTANCE.toDTO(branch)))
                .orElseGet(() ->
                        new BaseResponse("ERROR", "No se encontró ningún registro con el centro de costo: " + costCenter, null));
    }

    @QueryMapping
    @PreAuthorize("hasPermission('BRANCHES', 'VIEW')")
    public CustomPaginationDTO findBranchByCustomPagination(@Argument(name = "customPagination") CustomPaginationDTO customPagination) {
        customPagination.initializeDefaults();
        CustomPagination customPag = service.findByCustomPagination(CustomPaginationMapper.INSTANCE.toEntity(customPagination));
        return CustomPaginationMapper.INSTANCE.toDTO(customPag);
    }

    private BaseResponse validate(BranchDTO branch, boolean isUpdate) {
        BaseResponse response = branch.isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }

        response = branch.getAddress().isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }

        if (StringUtils.isBlank(branch.getPhoneNumber()) && StringUtils.isBlank(branch.getEmail())) {
            return new BaseResponse("ERROR", "Por cuestiones de logística, es necesario que la sucursal " +
                    "cuente con al menos un método de contacto, ya sea el número de teléfono o el correo electrónico.", null);
        }

        Optional<Branch> optBranch = service.findByCostCenter(branch.getCostCenter());
        if (optBranch.isPresent() && (!isUpdate || !Objects.equals(optBranch.get().getId(), branch.getId()))) {
            return new BaseResponse("ERROR", "Ya existe una sucursal con el centro de costo: " + branch.getCostCenter(), null);
        }

        Optional<User> optUser = userService.findByUsername(branch.getManager());
        if (optUser.isEmpty()) {
            return new BaseResponse("ERROR", "El gerente no es válido, no existe un usuario con el nombre: : " + branch.getManager(), null);
        }

        return null;
    }
}
