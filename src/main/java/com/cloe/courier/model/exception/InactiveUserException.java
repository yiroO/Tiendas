package com.cloe.courier.model.exception;

import org.springframework.security.core.AuthenticationException;

public class InactiveUserException extends AuthenticationException {
    /**
     * Constructs an {@code AuthenticationException} with the specified message and root
     * cause.
     *
     * @param msg   the detail message
     * @param cause the root cause
     */
    public InactiveUserException(String msg, Throwable cause) {
        super(msg, cause);
    }

    /**
     * Constructs an {@code AuthenticationException} with the specified message and no
     * root cause.
     *
     * @param msg the detail message
     */
    public InactiveUserException(String msg) {
        super(msg);
    }
}
