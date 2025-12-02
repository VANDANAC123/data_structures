package com.example.demo.config;


import com.example.demo.Utility.JWTutility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class JWTFilter {

    @Autowired
    SecurityConfig securityConfig;

    @Bean
    public SecurityFilterChain internalFilter(HttpSecurity http) throws Exception {

        System.out.println("Inside the internal filter method");

        return http.csrf(csrf -> csrf.ignoringRequestMatchers( "/h2-console/**" ,"/login",
                        "/swagger-ui/**",
                        "/v3/api-docs/**",
                        "/swagger-resources/**",
                        "/h2-console/**",
                        "/createCredentials"))
                .headers((headers->headers.frameOptions(f->f.disable()))).authorizeHttpRequests(auth -> auth.requestMatchers(
                                "/login",
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/swagger-resources/**",
                                "/h2-console/**",
                                "/createCredentials"
                        ).permitAll()
                        .anyRequest().authenticated())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(securityConfig, UsernamePasswordAuthenticationFilter.class).build();
    }










}
