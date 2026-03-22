package com.shubham.mishra.jwt_asymetric.config;

import com.shubham.mishra.jwt_asymetric.security.JWFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final JWFilter jwFilter;

    @Bean
    SecurityFilterChain filterChain(HttpSecurity httpSecurity){
    httpSecurity.csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(request->
                    request.requestMatchers("/auth/**").permitAll()
                            .anyRequest().authenticated());
    httpSecurity.addFilterBefore(jwFilter, UsernamePasswordAuthenticationFilter.class);
    return httpSecurity.build();
    }

}
