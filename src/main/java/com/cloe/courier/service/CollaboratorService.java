package com.cloe.courier.service;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.CollaboratorDTO;
import com.cloe.courier.model.entity.Collaborator;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface CollaboratorService extends Service {
    Optional<Collaborator> findById(Long id);
    Optional<Collaborator> findByEmail(String email);
    Optional<Collaborator> findByPhoneNumber(String phoneNumber);
    BaseResponse save(Collaborator collaborator);
    BaseResponse validate(CollaboratorDTO collaborator);
    CustomPagination findByCustomPagination(CustomPagination pagination);
}
