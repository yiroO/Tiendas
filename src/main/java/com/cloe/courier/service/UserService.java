package com.cloe.courier.service;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.UserDTO;
import com.cloe.courier.model.entity.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface UserService extends Service {
    Optional<User> findById(Long id);
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByCollaboratorId(Long collaboratorId);
    BaseResponse saveDTO(UserDTO dto, String password);
    BaseResponse changePassword(Long id, String newPassword);
    CustomPagination findByCustomPagination(CustomPagination pagination);
}
