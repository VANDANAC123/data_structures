package com.example.demo.config;

import com.example.demo.Utility.JWTutility;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

@Configuration
public class SecurityConfig extends OncePerRequestFilter {

    @Autowired
    JWTutility  jwTutility;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        String token=null;
        if(header==null || !header.startsWith("Bearer ")) {

             filterChain.doFilter(request,response );
             return;
        }
        if(header !=null && header.substring(0, 7).equals("Bearer ")) {
            token = header.substring(7);

        }
        Claims claim=jwTutility.validateToken(token);
        if(claim==null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired token");
            return;
        }
        String userName= jwTutility.getSubject(token);
        System.out.println("Username exists or not "+ userName);

        // If the userName is not null and there is no authentication in the context, set the authentication
        if(userName!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userName, null, new ArrayList<>());
            SecurityContextHolder.getContext().setAuthentication(auth);
        }
        filterChain.doFilter(request, response);
    }
}
