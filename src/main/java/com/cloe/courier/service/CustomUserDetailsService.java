package com.cloe.courier.service;

import com.cloe.courier.model.CustomUserDetails;
import com.cloe.courier.model.entity.User;
import com.cloe.courier.model.exception.InactiveUserException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserService service;

    /**
     * Locates the user based on the username. In the actual implementation, the search
     * may possibly be case sensitive, or case insensitive depending on how the
     * implementation instance is configured. In this case, the <code>UserDetails</code>
     * object that comes back may have a username that is of a different case than what
     * was actually requested..
     *
     * @param username the username identifying the user whose data is required.
     * @return a fully populated user record (never <code>null</code>)
     * @throws UsernameNotFoundException if the user could not be found or the user has no
     *                                   GrantedAuthority
     * @throws InactiveUserException if the user is inactive
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException, InactiveUserException {
        Optional<User> optUser = username.contains("@") ? service.findByEmail(username) : service.findByUsername(username);

        if (optUser.isEmpty()) {
            throw new UsernameNotFoundException("El usuario no existe.");
        }

        if (!optUser.get().isAlive()) {
            throw new InactiveUserException("El usuario esta deshabilitado.");
        } else {
            return new CustomUserDetails(optUser.get());
        }
    }
}
