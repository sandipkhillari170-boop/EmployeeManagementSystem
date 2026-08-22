package com.example.employeeManagementSystemAdvance.Filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class RequestLoggingFilter implements Filter {
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain filterChain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        String url = httpRequest.getRequestURI();
        String method = httpRequest.getMethod();

        System.out.println("url :"+ url);
        System.out.println("http Method :"+ method);

        filterChain.doFilter(request,response);
        System.out.println("DONE");
    }
}
