package org.kdhur.bookstore.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    @Order(1)
    public SecurityFilterChain adminSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/admin/**", "/api/admin/**")
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/admin/main")
                        .permitAll()
                        .anyRequest()
                        .hasRole("ADMIN")
                )
                .formLogin(form -> form
                        .loginPage("/admin/main")
                        .loginProcessingUrl("/admin/sign-in")
                        .defaultSuccessUrl("/admin/member-list", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/admin/sign-out")
                        .logoutSuccessUrl("/admin/main")
                );
        return http.build();
    }

    @Bean
    @Order(2)
    public SecurityFilterChain userSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/**")
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/mypage/**", "/order/**")
                        .hasRole("USER")
                        .anyRequest()
                        .permitAll()
                )
                .formLogin(form -> form
                        .loginPage("/sign-in")
                        .loginProcessingUrl("/sign-in/submit")
                        .defaultSuccessUrl("/main", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/sign-out")
                        .logoutSuccessUrl("/main")
                );
        return http.build();
    }
}
