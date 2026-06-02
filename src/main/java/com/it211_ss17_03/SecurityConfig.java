package com.it211_ss17_03;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails po = User.builder()
                .username("po")
                .password("{noop}123")
                .roles("PO")
                .build();

        UserDetails sm = User.builder()
                .username("sm")
                .password("{noop}123")
                .roles("SM")
                .build();

        UserDetails dev = User.builder()
                .username("dev")
                .password("{noop}123")
                .roles("DEV")
                .build();

        UserDetails qa = User.builder()
                .username("qa")
                .password("{noop}123")
                .roles("QA")
                .build();

        return new InMemoryUserDetailsManager(
                po,
                sm,
                dev,
                qa
        );
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}