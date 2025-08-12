package com.cloe.courier.model;


import com.cloe.courier.model.entity.Role;
import com.cloe.courier.model.entity.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

public class CustomUserDetails extends org.springframework.security.core.userdetails.User {

    private User user;

    public CustomUserDetails(User user) {
        super(user.getUsername(), user.getPassword(), user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .toList());
        this.user = user;
    }

    @JsonIgnore
    public List<Role> getRoles() {
        return user.getRoles();
    }

    @JsonIgnore
    public boolean isSuperUser() {
        return user.isSuperUser();
    }
}
