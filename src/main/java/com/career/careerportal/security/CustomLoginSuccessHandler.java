package com.career.careerportal.security;

import java.io.IOException;
import java.util.Collection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomLoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        for (GrantedAuthority auth : authorities) {

            if (auth.getAuthority().equals("ROLE_CANDIDATE")) {
                response.sendRedirect("/candidate/dashboard");
                return;
            }

            if (auth.getAuthority().equals("ROLE_COMPANY")) {
                response.sendRedirect("/company/dashboard");
                return;
            }
        }

        response.sendRedirect("/login?error=true");
    }
}