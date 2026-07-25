package com.cognizant.springlearn.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {

        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();

        manager.createUser(
                User.withUsername("admin")
                        .password(encoder.encode("pwd"))
                        .roles("ADMIN")
                        .build());

        manager.createUser(
                User.withUsername("user")
                        .password(encoder.encode("pwd"))
                        .roles("USER")
                        .build());

        return manager;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationManager authenticationManager)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/authenticate")
                        .hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/countries")
                        .authenticated()
                        .anyRequest()
                        .authenticated())

                .addFilter(new JwtAuthorizationFilter(authenticationManager))

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration)
            throws Exception {

        return authenticationConfiguration.getAuthenticationManager();
    }
}

/*
 * Spring Boot 4.0.7 Compatibility Note:
 * The Cognizant PDF uses deprecated APIs (WebSecurityConfigurerAdapter,
 * AuthenticationManagerBuilder, and antMatchers()) which are no longer
 * available in Spring Security 7. This implementation uses the recommended
 * Spring Boot 4 equivalents while preserving the same functionality.
 */
