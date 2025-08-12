package com.cloe.courier.service.imp;

import com.cloe.courier.mapper.CollaboratorMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.CollaboratorDTO;
import com.cloe.courier.model.entity.Collaborator;
import com.cloe.courier.repository.CollaboratorRepository;
import com.cloe.courier.service.CollaboratorService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;

@Component
public class CollaboratorServiceImp extends BaseServiceImp<Collaborator, Long> implements CollaboratorService {

    @Autowired
    private CollaboratorRepository repository;

    /**
     * @param email
     * @return
     */
    @Override
    @Transactional(readOnly = true)
    @Cacheable("collaboratorByEmail")
    public Optional<Collaborator> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    /**
     * @param phoneNumber
     * @return
     */
    @Override
    @Transactional(readOnly = true)
    @Cacheable("collaboratorByPhoneNumber")
    public Optional<Collaborator> findByPhoneNumber(String phoneNumber) {
        return repository.findByPhoneNumber(phoneNumber);
    }

    /**
     * @param collaborator
     * @return
     */
    @CachePut
    @Override
    @Transactional
    public BaseResponse<CollaboratorDTO> save(Collaborator collaborator) {
        return super.save(collaborator, CollaboratorMapper.INSTANCE::toDTO);
    }

    /**
     * @param collaborator
     * @return
     */
    @Override
    public BaseResponse validate(CollaboratorDTO collaborator) {
        BaseResponse response = collaborator.isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }

        boolean isUpdate = collaborator.getId() != null;

        if (collaborator.getAddress() != null) {
            response = collaborator.getAddress().isValid();
            if (response.getTitle().equals("ERROR")) {
                return response;
            }
        }

        if (StringUtils.isNotBlank(collaborator.getEmail())) {
            Optional<Collaborator> optCollaborator = this.findByEmail(collaborator.getEmail());
            if (optCollaborator.isPresent() && (!isUpdate || !Objects.equals(optCollaborator.get().getId(), collaborator.getId()))) {
                return new BaseResponse("ERROR", "Ya existe un colaborador con el correo electrónico: " + collaborator.getEmail(), null);
            }
        }

        if (StringUtils.isNotBlank(collaborator.getPhoneNumber())) {
            Optional<Collaborator> optCollaborator = this.findByPhoneNumber(collaborator.getPhoneNumber());
            if (optCollaborator.isPresent() && (!isUpdate || !Objects.equals(optCollaborator.get().getId(), collaborator.getId()))) {
                return new BaseResponse("ERROR", "Ya existe un colaborador en el teléfono: " + collaborator.getPhoneNumber(), null);
            }
        }
        return null;
    }

    /**
     * @param pagination
     * @return
     */
    @Override
    @Cacheable("collaborators")
    @Transactional(readOnly = true)
    public CustomPagination findByCustomPagination(CustomPagination pagination) {
        return super.findByCustomPagination(pagination, CollaboratorMapper.INSTANCE::toDTO);
    }
}
