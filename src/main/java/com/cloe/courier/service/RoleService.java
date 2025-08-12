package com.cloe.courier.service;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.entity.Role;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface RoleService extends Service {
    CustomPagination findByCustomPagination(CustomPagination pagination);
    Optional<Role> findById(Long id);
    Optional<Role> findByName(String name);
    Optional<Role> findByNameAndRoleAccessModule(String name, String module);
    BaseResponse save(Role role);
}
