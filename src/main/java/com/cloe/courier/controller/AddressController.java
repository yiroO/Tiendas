package com.cloe.courier.controller;

import com.cloe.courier.mapper.AddressMapper;
import com.cloe.courier.mapper.CustomPaginationMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.AddressDTO;
import com.cloe.courier.model.dto.CustomPaginationDTO;
import com.cloe.courier.model.entity.Address;
import com.cloe.courier.service.AddressService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Optional;

@Slf4j
@Controller
@CrossOrigin(origins = "*")
public class AddressController {

    @Autowired
    private AddressService service;

    @MutationMapping
    @PreAuthorize("hasPermission('ADDRESS', 'ADD')")
    public BaseResponse saveAddress(@Argument(name = "address") AddressDTO address) {
        BaseResponse response = address.isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }
        return service.save(AddressMapper.INSTANCE.toEntity(address));
    }

    @MutationMapping
    @PreAuthorize("hasPermission('ADDRESS', 'EDIT')")
    public BaseResponse updateAddress(@Argument(name = "address") AddressDTO address) {
        BaseResponse response = address.isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }
        return service.save(AddressMapper.INSTANCE.toEntity(address));
    }

    @QueryMapping
    @PreAuthorize("hasPermission('ADDRESS', 'VIEW')")
    public BaseResponse findAddressById(@Argument Long id) {
        Optional<Address> optAddress = service.findById(id);
        return optAddress.map(address ->
                new BaseResponse("OK", null, AddressMapper.INSTANCE.toDTO(address)))
                .orElseGet(() ->
                        new BaseResponse("ERROR", "No se encontró ningún registro con el ID: " + id, null));
    }

    @QueryMapping
    @PreAuthorize("hasPermission('ADDRESS', 'VIEW')")
    public CustomPaginationDTO findAddressByCustomPagination(@Argument(name = "customPagination") CustomPaginationDTO customPagination) {
        customPagination.initializeDefaults();
        CustomPagination pagination = service.findByCustomPagination(CustomPaginationMapper.INSTANCE.toEntity(customPagination));
        return CustomPaginationMapper.INSTANCE.toDTO(pagination);
    }
}
