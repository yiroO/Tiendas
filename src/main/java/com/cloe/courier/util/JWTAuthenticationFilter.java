package com.cloe.courier.util;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.exception.InactiveUserException;
import com.cloe.courier.service.CustomUserDetailsService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JWTGenerator generator;

    @Autowired
    private CustomUserDetailsService service;

    /**
     * Same contract as for {@code doFilter}, but guaranteed to be
     * just invoked once per request within a single request thread.
     * See {@link #shouldNotFilterAsyncDispatch()} for details.
     * <p>Provides HttpServletRequest and HttpServletResponse arguments instead of the
     * default ServletRequest and ServletResponse ones.
     *
     * @param request
     * @param response
     * @param filterChain
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = this.getToken(request);
            if (StringUtils.hasText(token) && generator.validateToken(token)) {
                String username = generator.getUsernameFromToken(token);
                UserDetails user = service.loadUserByUsername(username);
                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
            filterChain.doFilter(request, response);
        } catch (ExpiredJwtException ex) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            BaseResponse resp = new BaseResponse("ERROR", "El Token ha expirado, inicie sesión nuevamente. " + ex.getMessage(), null);
            response.getWriter().write(resp.toString());
            response.getWriter().flush();
        } catch (JwtException | IllegalArgumentException | UsernameNotFoundException | InactiveUserException ex) {
            String message = ex instanceof JwtException || ex instanceof IllegalArgumentException ? "El Token no es valido. " + ex.getMessage() :
                    ex instanceof UsernameNotFoundException ? "El usuario no existe." :
                            "El usuario ha sido deshabilitado, ya no tiene acceso al sistema.";
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            BaseResponse resp = new BaseResponse("ERROR", message, null);
            response.getWriter().write(resp.toString());
            response.getWriter().flush();
        }
    }

    private String getToken(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (StringUtils.hasText(token) && token.startsWith("Bearer ")) {
            return token.substring(7);
        }
        return null;
    }
}
