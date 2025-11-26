package com.example.ofos.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configure(http))  // enable CORS
            .authorizeHttpRequests(auth -> auth

                    //-----------------------------
                    // PUBLIC ENDPOINTS
                    //-----------------------------
                    .requestMatchers("/auth/**").permitAll()

                    //-----------------------------
                    // ROLE BASED ENDPOINTS
                    //-----------------------------
                    .requestMatchers("/api/admin/**").hasAuthority("ADMIN")
                    .requestMatchers("/api/customer/**").hasAuthority("CUSTOMER")
                    .requestMatchers("/api/delivery/dashboard/**").hasAuthority("DELIVERY")

                    //-----------------------------
                    // GENERAL AUTHENTICATED
                    //-----------------------------
                    .requestMatchers("/api/restaurants/**").authenticated()
                    .requestMatchers("/api/food/**").authenticated()
                    .requestMatchers("/api/cart/**").authenticated()
                    .requestMatchers("/api/order/**").authenticated()
                    .requestMatchers("/api/delivery/**").authenticated()
                    .requestMatchers("/api/profile/**").authenticated()
                    .requestMatchers("/api/address/**").authenticated()

                    //-----------------------------
                    .anyRequest().authenticated()
            )
            .sessionManagement(session ->
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}