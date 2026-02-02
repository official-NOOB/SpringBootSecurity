package com.nt.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

   
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {

        UserDetails user1 = User.withUsername("raja")
                .password(encoder.encode("rani"))
                .roles("CUSTOMER")
                .build();

        UserDetails user2 = User.withUsername("rajesh")
                .password(encoder.encode("hyd"))
                .roles("MANAGER")
                .build();

        UserDetails user3 = User.withUsername("ramesh")
                .password(encoder.encode("delhi"))
                .roles("VISITOR")
                .build();

        return new InMemoryUserDetailsManager(user1, user2, user3);
    }

    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/").permitAll()
                .requestMatchers("/offer").authenticated()
                .requestMatchers("/balance").hasAnyRole("CUSTOMER", "MANAGER")
                .requestMatchers("/loan_approved").hasRole("MANAGER")
                .anyRequest().authenticated()
            )
            .formLogin(Customizer.withDefaults())
            .logout(Customizer.withDefaults())
            .exceptionHandling(ex -> ex
                .accessDeniedPage("/denied")
            )
            .sessionManagement(session -> session
                .maximumSessions(2)
                .maxSessionsPreventsLogin(true)
            );

        return http.build();
    }
}
