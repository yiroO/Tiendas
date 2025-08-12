package com.cloe.courier.controller;

import com.cloe.courier.mapper.CollaboratorMapper;
import com.cloe.courier.mapper.CustomPaginationMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.CollaboratorDTO;
import com.cloe.courier.model.dto.CustomPaginationDTO;
import com.cloe.courier.model.entity.Collaborator;
import com.cloe.courier.service.CollaboratorService;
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
public class CollaboratorController {

    @Autowired
    private CollaboratorService service;

    @MutationMapping
    @PreAuthorize("hasPermission('COLLABORATORS', 'ADD')")
    public BaseResponse saveCollaborator(@Argument(name = "collaborator") CollaboratorDTO collaborator) {
        BaseResponse response = service.validate(collaborator);
        if (response != null) {
            return response;
        }
        return service.save(CollaboratorMapper.INSTANCE.toEntity(collaborator));
    }

    @MutationMapping
    @PreAuthorize("hasPermission('COLLABORATORS', 'EDIT')")
    public BaseResponse updateCollaborator(@Argument(name = "collaborator") CollaboratorDTO collaborator) {
        BaseResponse response = service.validate(collaborator);
        if (response != null) {
            return response;
        }
        return service.save(CollaboratorMapper.INSTANCE.toEntity(collaborator));
    }

    @QueryMapping
    @PreAuthorize("hasPermission('COLLABORATORS', 'VIEW')")
    public BaseResponse findCollaboratorById(@Argument Long id) {
        Optional<Collaborator> optCollaborator = service.findById(id);
        return optCollaborator.map(collaborator ->
                        new BaseResponse("OK", null, CollaboratorMapper.INSTANCE.toDTO(collaborator)))
                .orElseGet(() ->
                        new BaseResponse("ERROR", "No se encontró ningún registro con el ID: " + id, null));
    }

    @QueryMapping
    @PreAuthorize("hasPermission('COLLABORATORS', 'VIEW')")
    public CustomPaginationDTO findCollaboratorByCustomPagination(@Argument(name = "customPagination") CustomPaginationDTO customPagination) {
        customPagination.initializeDefaults();
        CustomPagination customPag = service.findByCustomPagination(CustomPaginationMapper.INSTANCE.toEntity(customPagination));
        return CustomPaginationMapper.INSTANCE.toDTO(customPag);
    }
}
