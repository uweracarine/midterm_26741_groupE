package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SECURITY CONFIGURATION
 * ----------------------
 * Configures Spring Security for the Prison Management System.
 *
 * - Form-based login at /login
 * - All pages except /login require authentication
 * - BCrypt password hashing for secure password storage
 * - Two users: admin (full access) and officer (read access)
 *
 * The H2 console is also permitted for development/exam purposes.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

        /**
         * Password encoder using BCrypt algorithm.
         * BCrypt is a one-way hash â€” passwords are never stored in plain text.
         */
        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        /**
         * In-memory user store with two accounts.
         * In a real system, this would query the database.
         */
        @Bean
        public UserDetailsService userDetailsService(PasswordEncoder encoder) {
                UserDetails admin = User.builder()
                                .username("admin")
                                .password(encoder.encode("admin123"))
                                .roles("ADMIN", "OFFICER")
                                .build();

                UserDetails officer = User.builder()
                                .username("officer")
                                .password(encoder.encode("officer123"))
                                .roles("OFFICER")
                                .build();

                return new InMemoryUserDetailsManager(admin, officer);
        }

        /**
         * HTTP Security rules.
         * - Permit everyone to access /login and static assets
         * - Require authentication for all other routes
         * - Custom login page at /login
         * - Logout clears the session and redirects to /login
         */
        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                // Disable CSRF since this is a pure REST API
                                .csrf(csrf -> csrf.disable())
                                .authorizeHttpRequests(auth -> auth
                                                // Allow H2 console
                                                .requestMatchers("/h2-console/**").permitAll()
                                                // All other requests need authentication
                                                .anyRequest().authenticated())
                                // Use HTTP Basic Authentication for Postman
                                .httpBasic(org.springframework.security.config.Customizer.withDefaults())
                                .headers(headers -> headers
                                                .frameOptions(frame -> frame.sameOrigin()) // Allow H2 console frames
                                );

                return http.build();
        }
}
