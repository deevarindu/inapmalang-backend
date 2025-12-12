package com.inapmalang.inapmalang_backend.config;

import com.inapmalang.inapmalang_backend.security.JwtAuthenticationFilter;
import com.inapmalang.inapmalang_backend.security.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@RequiredArgsConstructor
@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final UserDetailsServiceImpl userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/**",
                                "/api/penginapan",
                                "/api/penginapan/**",
                                "/api/review",
                                "/api/review/**",
                                "/api/promosi",
                                "/api/promosi/**",
                                "/api/sewa",
                                "/api/sewa/**",
                                "/swagger-ui/**",
                                "/v3/api-docs/**"
                        ).permitAll()

                        // Hanya MERCHANT yang bisa CREATE/UPDATE/DELETE penginapan
                        .requestMatchers("/api/penginapan/create", "/api/penginapan/update", "/api/penginapan/delete")
                        .hasRole("MERCHANT")

                        // Hanya user yang login bisa buat review
                        .requestMatchers("/api/review/create", "/api/review/update", "/api/review/delete")
                        .authenticated()

                        // Hanya user yang login bisa sewa
                        .requestMatchers("/api/sewa/create", "/api/sewa/update", "/api/sewa/delete")
                        .authenticated()

                        // Semua endpoint lain ditolak
                        .anyRequest().denyAll()
                )
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}