
package com.subham.courseapp.security;

import com.subham.courseapp.repo.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

 @Bean
 UserDetailsService userDetailsService(UserRepository users) {
  return email -> users.findByEmail(email)
          .map(user -> org.springframework.security.core.userdetails.User
                  .withUsername(user.getEmail())
                  .password(user.getPassword())
                  .roles(user.getRole().name())
                  .disabled(!user.isEnabled())
                  .build())
          .orElseThrow(() ->
                  new org.springframework.security.core.userdetails.UsernameNotFoundException(
                          "User not found"));
 }

 @Bean
 PasswordEncoder passwordEncoder() {
  return new BCryptPasswordEncoder();
 }

 @Bean
 SecurityFilterChain filterChain(
         HttpSecurity http,
         JwtAuthenticationFilter jwt) throws Exception {

  http
          .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**"))

          .sessionManagement(session ->
                  session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))

          .authorizeHttpRequests(auth -> auth

                  .requestMatchers(
                          "/", "/login", "/error",
                          "/css/**", "/js/**",
                          "/swagger-ui/**", "/swagger-ui.html",
                          "/v3/api-docs/**", "/api/auth/**"
                  ).permitAll()

                  .requestMatchers("/admin/**").hasRole("ADMIN")

                  .requestMatchers("/trainer/**").hasRole("TRAINER")

                  .requestMatchers("/student/**").hasRole("STUDENT")

                  .requestMatchers(HttpMethod.POST, "/api/courses/**")
                  .hasRole("ADMIN")

                  .requestMatchers(HttpMethod.PUT, "/api/courses/**")
                  .hasRole("ADMIN")

                  .requestMatchers(HttpMethod.DELETE, "/api/courses/**")
                  .hasRole("ADMIN")

                  .requestMatchers("/api/enrollments/**", "/api/payments/**")
                  .hasRole("STUDENT")

                  .requestMatchers(HttpMethod.POST, "/api/reviews/**")
                  .hasRole("STUDENT")
                  .requestMatchers(HttpMethod.GET, "/api/reviews/course/**").permitAll()
                  .requestMatchers("/api/**").authenticated()

                  .anyRequest().permitAll()
          )

          .formLogin(form -> form
                  .loginPage("/login")
                  .usernameParameter("email")
                  .defaultSuccessUrl("/dashboard", true)
                  .permitAll()
          )

          .logout(logout ->
                  logout.logoutSuccessUrl("/login?logout")
          );

  http.addFilterBefore(
          jwt,
          UsernamePasswordAuthenticationFilter.class
  );

  return http.build();
 }
}
