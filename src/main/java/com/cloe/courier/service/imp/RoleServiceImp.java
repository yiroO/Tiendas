package com.cloe.courier.service.imp;

import com.cloe.courier.mapper.RoleMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.RoleDTO;
import com.cloe.courier.model.entity.Role;
import com.cloe.courier.repository.RoleRepository;
import com.cloe.courier.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
public class RoleServiceImp extends BaseServiceImp<Role, Long> implements RoleService {

    @Autowired
    private RoleRepository repository;

    /**
     * @param name
     * @return
     */
    @Override
    @Cacheable("roleByName")
    @Transactional(readOnly = true)
    public Optional<Role> findByName(String name) {
        return repository.findByName(name);
    }

    /**
     * @param role
     * @return
     */
    @CachePut
    @Override
    @Transactional
    public BaseResponse<RoleDTO> save(Role role) {
        return super.save(role, RoleMapper.INSTANCE::toDTO);
    }

    /**
     * @param pagination
     * @return
     */
    @Override
    @Cacheable("roles")
    @Transactional(readOnly = true)
    public CustomPagination findByCustomPagination(CustomPagination pagination) {
        return super.findByCustomPagination(pagination, RoleMapper.INSTANCE::toDTO);
    }

    /**
     * @param name
     * @param module
     * @return
     */
    @Override
    @Cacheable("roleByNameAndAccessModule")
    @Transactional(readOnly = true)
    public Optional<Role> findByNameAndRoleAccessModule(String name, String module) {
        return repository.findByNameAndRoleAccessModule(name, module);
    }
}
