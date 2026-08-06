package com.techline.spareparts.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {
        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

        if (roles.contains("ROLE_ADMIN")) {
            response.sendRedirect("/admin");
        } else if (roles.contains("ROLE_INVENTORY_MANAGER")) {
            response.sendRedirect("/inventory");
        } else if (roles.contains("ROLE_SALES_OFFICER")) {
            response.sendRedirect("/sales");
        } else if (roles.contains("ROLE_PROCUREMENT_OFFICER")) {
            response.sendRedirect("/suppliers");
        } else if (roles.contains("ROLE_CUSTOMER_SERVICE_REP")) {
            response.sendRedirect("/warranty");
        } else {
            response.sendRedirect("/store");
        }
    }
}
