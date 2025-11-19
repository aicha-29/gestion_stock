package com.pharmacie.gestion_pharmacie.config;

import com.pharmacie.gestion_pharmacie.services.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public static PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        // Pages publiques
                        .requestMatchers("/", "/login", "/register", "/css/**", "/js/**", "/images/**").permitAll()

                        // Accès par rôle
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/pharmacien/**").hasAnyRole("ADMIN", "PHARMACIEN")
                        .requestMatchers("/caissier/**").hasAnyRole("ADMIN", "CAISSIER")
                        .requestMatchers("/client/**").hasAnyRole("ADMIN", "CLIENT", "PHARMACIEN", "CAISSIER")

                        // API
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/pharmacien/**").hasAnyRole("ADMIN", "PHARMACIEN")
                        .requestMatchers("/api/caissier/**").hasAnyRole("ADMIN", "CAISSIER")
                        .requestMatchers("/api/client/**").hasAnyRole("ADMIN", "CLIENT", "PHARMACIEN", "CAISSIER")

                        // Tout le reste demande authentification
                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/redirect-by-role", true)
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")                    // 🔥 NO MORE AntPathRequestMatcher
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )

                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/access-denied")
                );

        return http.build();
    }

    // 🔥 Nouvelle façon d’intégrer UserDetailsService en Spring Security 6
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}
