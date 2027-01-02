package org.example.scoreboard.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
@Slf4j
public class RequestLoggingFilter extends OncePerRequestFilter {
    private static final String REQUEST_ID_KEY = "requestId";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String requestId = UUID.randomUUID().toString().substring(0, 8);
        MDC.put(REQUEST_ID_KEY, requestId);
        long startedAt = System.nanoTime();
        try {
            filterChain.doFilter(request, response);
        } finally {

            try {
                long durationMs = (System.nanoTime() - startedAt) / 1_000_000;
                String query = request.getQueryString();
                String path = query == null
                        ? request.getRequestURI()
                        : request.getRequestURI() + "?" + query;

                log.info("{} {} -> {} ({} ms)",
                        request.getMethod(), path, response.getStatus(), durationMs);
            } finally {
                MDC.remove(REQUEST_ID_KEY);
            }
        }
    }
}
