package com.cloe.courier.controller;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.dto.UserDTO;
import com.cloe.courier.model.entity.User;
import com.cloe.courier.service.UserService;
import com.cloe.courier.util.PasswordGenerator;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Objects;
import java.util.Optional;

@Slf4j
@Controller
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private PasswordEncoder encoder;

    @MutationMapping
    @PreAuthorize("hasPermission('USERS', 'ADD')")
    public BaseResponse saveUser(@Argument(name = "user") UserDTO user) {
        BaseResponse response = this.validate(user, false);
        if (response != null) {
            return response;
        }

        String password = null;

        if (StringUtils.isBlank(user.getPassword())) {
            password = PasswordGenerator.generateRandomPassword();
        }

        user.setPassword(encoder.encode(StringUtils.isNotBlank(user.getPassword()) ? user.getPassword() : password));

        return service.saveDTO(user, password);
    }

    private BaseResponse validate(UserDTO user, boolean isUpdate) {
        BaseResponse response = user.isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }

        if (!user.isSuperUser()) {
            if (user.getRoles() == null || user.getRoles().isEmpty()) {
                return new BaseResponse("ERROR", "El usuario debe tener un rol asignado, verifique la información e inténtelo de nuevo.", null);
            }
        }

        Optional<User> optUser = service.findByUsername(user.getUsername());
        if (optUser.isPresent() && (!isUpdate || !Objects.equals(optUser.get().getId(), user.getId()))) {
            return new BaseResponse("ERROR", "Ya existe un usuario con el nombre: " + user.getUsername(), null);
        }

        optUser = service.findByEmail(user.getEmail());
        if (optUser.isPresent() && (!isUpdate ||!Objects.equals(optUser.get().getId(), user.getId()))) {
            return new BaseResponse("ERROR", "Ya existe un usuario con el email: " + user.getEmail(), null);
        }

        return null;
    }
}
