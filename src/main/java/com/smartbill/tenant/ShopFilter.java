package com.smartbill.tenant;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ShopFilter extends OncePerRequestFilter {
    public static final String SHOP_HEADER = "X-SHOP-ID";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String header = request.getHeader(SHOP_HEADER);
        try {
            if (header != null) {
                try {
                    TenantContext.setCurrentShop(Long.parseLong(header));
                } catch (NumberFormatException e) {
                    // ignore or log - invalid header
                }
            }
            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}
