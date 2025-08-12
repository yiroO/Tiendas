package com.cloe.courier.service.imp;

import com.cloe.courier.mapper.UserMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.BranchDTO;
import com.cloe.courier.model.dto.RoleDTO;
import com.cloe.courier.model.dto.UserDTO;
import com.cloe.courier.model.entity.Branch;
import com.cloe.courier.model.entity.Role;
import com.cloe.courier.model.entity.User;
import com.cloe.courier.repository.UserRepository;
import com.cloe.courier.service.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Component
public class UserServiceImp extends BaseServiceImp<User, Long> implements UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private RoleService roleService;

    @Autowired
    private BranchService branchService;

    @Autowired
    private CollaboratorService collaboratorService;

    @Autowired
    private MailService mailService;

//    @Autowired
//    private PasswordEncoder encoder;

    /**
     * @param username
     * @return
     */
    @Override
    @Cacheable("userByName")
    @Transactional(readOnly = true)
    public Optional<User> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    /**
     * @param email
     * @return
     */
    @Override
    @Cacheable("userByEmail")
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    /**
     * @param collaboratorId
     * @return
     */
    @Override
    @Cacheable("userByCollaborator")
    @Transactional(readOnly = true)
    public Optional<User> findByCollaboratorId(Long collaboratorId) {
        return repository.findByCollaboratorId(collaboratorId);
    }

    /**
     * @param dto
     * @param password
     * @return
     */
    @CachePut
    @Override
    @Transactional
    public BaseResponse<UserDTO> saveDTO(UserDTO dto, String password) {
        User user = UserMapper.INSTANCE.toEntity(dto);
        boolean isUpdate = dto.getId() != null;

        // We verify that the user being updated exists.
        Optional<User> optUser = Optional.empty();
        if (isUpdate) {
            optUser = this.findById(dto.getId());
            if (optUser.isEmpty()) {
                return new BaseResponse("ERROR", "No existe un usuario con el identificador: " + dto.getId(), null);
            }
        } else {
            user.setPassword(dto.getPassword());
        }

        // If the user being added to the system is not a Super, the roles to be added are verified.
        // TODO: Check if it's possible to obtain the same result with a query for multiple identifiers.
        //  The goal is to identify if a specific role doesn't exist.
        if (!dto.isSuperUser()) {
            List<Role> roles = new ArrayList<>();
            for (RoleDTO role : dto.getRoles()) {
                Optional<Role> optRole = roleService.findById(role.getId());
                if (optRole.isPresent()) {
                    roles.add(optRole.get());
                } else {
                    return new BaseResponse<>("ERROR", "No existe el rol con el identificador: " + role.getId(), null);
                }
            }

            if (!roles.isEmpty()) {
                user.setRoles(roles);
            } else {
                return new BaseResponse<>("ERROR", "El usuario debe tener un rol asignado, verifique la información e inténtelo de nuevo.", null);
            }
        }

        // The branches assigned to the user are validated to verify their existence.
        // TODO: Check if it's possible to obtain the same result with a query for multiple identifiers.
        //  The goal is to identify if a specific role doesn't exist.
        if (dto.getBranches() != null && !dto.getBranches().isEmpty()) {
            List<Branch> branches = new ArrayList<>();
            for (BranchDTO branch : dto.getBranches()) {
                Optional<Branch> optBranch = branchService.findById(branch.getId());
                if (optBranch.isPresent()) {
                    branches.add(optBranch.get());
                } else {
                    return new BaseResponse<>("ERROR", "No existe la sucursal con el identificador: " + branch.getId(), null);
                }
            }
            if (!branches.isEmpty()) {
                user.setBranches(branches);
            }
        }

        // We verify the collaborator to ensure that no similar ones exist and that there are no duplicates.
        if (dto.getCollaborator() != null) {
            BaseResponse response = collaboratorService.validate(dto.getCollaborator());
            if (response != null) {
                return response;
            }

            if (dto.getCollaborator().getId() != null) {
                optUser = this.findByCollaboratorId(dto.getCollaborator().getId());
                if (optUser.isPresent() && (!isUpdate || !Objects.equals(optUser.get().getId(), dto.getCollaborator().getId()))) {
                    return new BaseResponse("ERROR", "Ya existe un usuario con el identificador de colaborador: " + dto.getCollaborator().getId(), null);
                }
            }
        }

        try {
            BaseResponse response = super.save(user, UserMapper.INSTANCE::toDTO);

            if (StringUtils.isNotBlank(password)) {
                BaseResponse newResponse = mailService.sendPassword(user.getEmail(), user.getUsername(), password, isUpdate);
                response.setTitle(newResponse.getTitle());
                response.setMessage(newResponse.getMessage());
            }
            return response;
        } catch (Exception e) {
            return new BaseResponse<>("ERROR", e.getMessage(), null);
        }
    }

    /**
     * @param id
     * @param newPassword
     * @return
     */
    @Override
    public BaseResponse changePassword(Long id, String newPassword) {
        BaseResponse response = new BaseResponse<>("OK", null, null);
//        String password = StringUtils.isNotBlank(newPassword) ? newPassword : PasswordGenerator.generateRandomPassword();
//        boolean sendEmail = StringUtils.isBlank(newPassword);
//        Optional<User> optUser = this.findById(id);
//        if (optUser.isEmpty()) {
//            return new BaseResponse("ERROR", "No existe un usuario con el identificador: " + id, null);
//        }
//
//        try {
//            optUser.get().setPassword(encoder.encode(password));
//            User saveUser = repository.save(optUser.get());
//            response.setData(UserMapper.INSTANCE.toDTO(saveUser));
//        } catch (Exception e) {
//            return new BaseResponse("ERROR", e.getMessage(), null);
//        }
//
//        if (sendEmail) {
//            //
//        }
        return response;
    }

    /**
     * @param pagination
     * @return
     */
    @Override
    public CustomPagination findByCustomPagination(CustomPagination pagination) {
        return super.findByCustomPagination(pagination, UserMapper.INSTANCE::toDTO);
    }
}
