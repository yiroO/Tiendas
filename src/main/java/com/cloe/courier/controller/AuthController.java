package com.cloe.courier.controller;

import com.cloe.courier.mapper.UserMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.dto.AuthDTO;
import com.cloe.courier.model.entity.User;
import com.cloe.courier.service.UserService;
import com.cloe.courier.util.JWTGenerator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Controller
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserService service;

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private JWTGenerator generator;

    @MutationMapping
    public BaseResponse login(@Argument(name = "user") AuthDTO user) {
        BaseResponse response = user.isValid();
        if (response.getTitle().equals("ERROR")) {
            return response;
        }

        Optional<User> optUser = user.getUser().contains("@") ? service.findByEmail(user.getUser()) : service.findByUsername(user.getUser());
        if (optUser.isEmpty()) {
            return new BaseResponse("ERROR", "Usuario o contraseña incorrectos", null);
        }

        Authentication auth = manager.authenticate(new UsernamePasswordAuthenticationToken(user.getUser(), user.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(auth);
        Map<String, Object> object = new HashMap<>();
        object.put("token", generator.getToken(auth));
        object.put("user", UserMapper.INSTANCE.toDTO(optUser.get()));
        return new BaseResponse("OK", "token", object);
    }
}
