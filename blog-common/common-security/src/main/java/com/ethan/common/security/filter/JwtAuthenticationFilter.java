package com.ethan.common.security.filter;

import com.ethan.common.core.constant.CommonConstants;
import com.ethan.common.security.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * 下游服务（非 Gateway）使用此过滤器解析 Gateway 注入的用户信息头
 */
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String userId = request.getHeader(CommonConstants.USER_ID_HEADER);
        String username = request.getHeader(CommonConstants.USERNAME_HEADER);
        // Gateway 已完成 JWT 校验并注入用户信息头，下游服务直接信任
        if (StringUtils.hasText(userId) && StringUtils.hasText(username)) {
            // 可在此处设置 SecurityContext（如果引入了 Spring Security）
        }
        filterChain.doFilter(request, response);
    }
}
