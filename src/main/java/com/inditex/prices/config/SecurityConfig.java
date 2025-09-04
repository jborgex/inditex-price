package com.inditex.prices.config;

import com.inditex.prices.exception.ErrorResponse;
import com.inditex.prices.utils.JsonUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Collections;

@Configuration
public class SecurityConfig {

    @Value("${api.security.key:secret123}")
    private String apiKey;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/h2-console/**").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(new ApiKeyFilter(apiKey), BasicAuthenticationFilter.class)
                .build();
    }

    static class ApiKeyFilter extends OncePerRequestFilter {

        private final String expectedKey;

        public ApiKeyFilter(String expectedKey) {
            this.expectedKey = expectedKey;
        }

        @Override
        protected void doFilterInternal(HttpServletRequest request,
                                        HttpServletResponse response,
                                        FilterChain filterChain) throws ServletException, IOException {

            if (isPublicPath(request.getRequestURI())) {
                filterChain.doFilter(request, response);
                return;
            }

            String header = request.getHeader("X-API-KEY");
            if (!isValidApiKey(header)) {
                sendUnauthorizedResponse(response, request.getRequestURI());
                return;
            }

            SecurityContextHolder.getContext()
                    .setAuthentication(new UsernamePasswordAuthenticationToken(
                            "apiKeyUser", null, Collections.emptyList()
                    ));

            filterChain.doFilter(request, response);
        }

        private boolean isPublicPath(String path) {
            return path.startsWith("/swagger-ui")
                    || path.startsWith("/v3/api-docs")
                    || path.startsWith("/h2-console");
        }

        private boolean isValidApiKey(String header) {
            return header != null && header.equals(expectedKey);
        }

        private void sendUnauthorizedResponse(HttpServletResponse response, String path) throws IOException {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write(JsonUtils.toJson(
                    new ErrorResponse(
                            LocalDateTime.now().toString(),
                            401,
                            "Unauthorized",
                            "Invalid or missing API key",
                            path
                    )
            ));
        }
    }
}
