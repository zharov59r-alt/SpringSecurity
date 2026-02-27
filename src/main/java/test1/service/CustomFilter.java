package test1.service;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
//@Component
public class CustomFilter extends OncePerRequestFilter {

    @Value("${authorization.key}")
    private String authorizationKey;
/*
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        var httpRequest = (HttpServletRequest) request;
        var httpResponse = (HttpServletResponse) response;
        log.info("Hello i'm filter");
        chain.doFilter(request, response);

        var httpRequest = (HttpServletRequest) request;
        var httpResponse = (HttpServletResponse) response;
        String authentication = httpRequest.getHeader("Authorization");
        log.info(authentication);
        log.info(authorizationKey);
        if (authorizationKey.equals(authentication))
            chain.doFilter(request, response);
        else
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

    }
*/
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authentication = request.getHeader("Authorization");
        log.info("authentication = " + authentication);
        log.info("authorizationKey = " + authorizationKey);
        if (authorizationKey.equals(authentication))
            filterChain.doFilter(request, response);
        else
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

    }
}
