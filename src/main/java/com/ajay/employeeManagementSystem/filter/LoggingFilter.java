package com.ajay.employeeManagementSystem.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        long start = System.currentTimeMillis();

        chain.doFilter(request, response);

        long time = System.currentTimeMillis() - start;

        System.out.println(
                "METHOD: " + req.getMethod() +
                " | URL: " + req.getRequestURI() +
                " | STATUS: " + res.getStatus() +
                " | TIME: " + time + "ms"
        );
    }
}
