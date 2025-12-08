package com.archit.rideshare.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.archit.rideshare.util.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecConfig {

    private final JwtFilter jwtFilter;

    public SecConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain secFilter(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/debug/**").permitAll() // temp
                        .requestMatchers(org.springframework.http.HttpMethod.POST, "/api/v1/rides")
                            .hasAuthority("ROLE_USER")
                        .requestMatchers(org.springframework.http.HttpMethod.GET, "/api/v1/user/rides")
                            .hasAuthority("ROLE_USER")
                        .requestMatchers(org.springframework.http.HttpMethod.GET, "/api/v1/driver/rides/requests")
                            .hasAuthority("ROLE_DRIVER")
                        .requestMatchers(org.springframework.http.HttpMethod.POST, "/api/v1/driver/rides/*/accept")
                            .hasAuthority("ROLE_DRIVER")
                        .requestMatchers(org.springframework.http.HttpMethod.POST, "/api/v1/rides/*/complete")
                            .hasAnyAuthority("ROLE_USER", "ROLE_DRIVER")
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder pwdEnc() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authMgr(AuthenticationConfiguration cfg) throws Exception {
        return cfg.getAuthenticationManager();
    }
}
