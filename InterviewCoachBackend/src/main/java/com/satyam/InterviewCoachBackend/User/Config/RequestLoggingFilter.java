package com.satyam.InterviewCoachBackend.User.Config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long start = System.currentTimeMillis();

        filterChain.doFilter(request, response);

        long end = System.currentTimeMillis();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");

        String indianTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"))
                .format(formatter);

        System.out.println("\n================ API REQUEST ================");
        System.out.println("Time          : " + indianTime);
        System.out.println("Method        : " + request.getMethod());
        System.out.println("URI           : " + request.getRequestURI());
        System.out.println("Status        : " + response.getStatus());
        System.out.println("Client IP     : " + request.getRemoteAddr());
        System.out.println("Response Time : " + (end - start) + " ms");
        System.out.println("=============================================\n");
    }
}