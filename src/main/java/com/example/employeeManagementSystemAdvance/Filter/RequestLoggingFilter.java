package com.example.employeeManagementSystemAdvance.Filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
public class RequestLoggingFilter implements Filter {
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain filterChain)
            throws IOException, ServletException {

        //REQUEST
        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        //RESPONSE
        HttpServletResponse httpResponse =
                (HttpServletResponse) response;

        String requestId = UUID.randomUUID().toString();
        httpResponse.setHeader("Request-TD",  requestId);

        //REQUEST INFORMATION
        String url = httpRequest.getRequestURI();
        String method = httpRequest.getMethod();
        Long satrTime = System.currentTimeMillis();

        //PRINT INFORMATION
        System.out.println("url :"+ url);
        System.out.println("http Method :"+ method);

        // REQUSR GOES TO CONTROLLER
        try
        {
            filterChain.doFilter(request,response);

        } catch(Exception e){}
        finally {
            Long endTime = System.currentTimeMillis();
            Long duration = endTime - satrTime;
            System.out.println(httpResponse.getStatus());
            System.out.println("total duration : "+ duration);

            System.out.println("DONE");
        }



        //RESPONSE INFORMATION

    }
}
