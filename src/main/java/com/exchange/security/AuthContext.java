package com.exchange.security;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.exchange.api.bean.EXUser;

public final class AuthContext {

    private AuthContext() {
    }

    public static EXUser getCurrentUser() {
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        if (!(requestAttributes instanceof ServletRequestAttributes)) {
            return null;
        }

        HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
        Object currentUser = request.getAttribute("authUser");
        if (currentUser instanceof EXUser) {
            return (EXUser) currentUser;
        }

        return null;
    }
}
