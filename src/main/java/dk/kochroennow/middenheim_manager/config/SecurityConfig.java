package dk.kochroennow.middenheim_manager.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/", "/login", "/register", "/css/**", "/js/**", "/images/**", "/error").permitAll()

                        //gm endpoints
                        .requestMatchers("/admin/**").hasRole("GAME_MASTER")
                        .requestMatchers("/api/npc/create").hasRole("GAME_MASTER")
                        .requestMatchers("/api/npc/*/edit").hasRole("GAME_MASTER")
                        .requestMatchers("/api/npc/*/delete").hasRole("GAME_MASTER")
                        .requestMatchers("/api/npc/*/visibility").hasRole("GAME_MASTER")
                        .requestMatchers("/api/relation/*/edit").hasRole("GAME_MASTER")
                        .requestMatchers("/api/relation/*/delete").hasRole("GAME_MASTER")
                        .requestMatchers("/api/note/gm").hasRole("GAME_MASTER")

                        //gm and player endpoints
                        .requestMatchers("/dashboard", "/npc/**", "/mindmap/**").hasAnyRole("GAME_MASTER", "PLAYER")
                        .requestMatchers("/api/npc/list").hasAnyRole("GAME_MASTER", "PLAYER")
                        .requestMatchers("/api/note/create").hasAnyRole("GAME_MASTER", "PLAYER")

                        // All other requests require authentication
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/error/403")
                )
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/api/**") // Disable CSRF for API endpoints if needed
                );

        return httpSecurity.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
