package com.gimnasio.gimnasiomarcosweb.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean
    UserDetailsService userDetailsService(PasswordEncoder encoder) {
        return new InMemoryUserDetailsManager(
            User.withUsername("admin").password(encoder.encode("Admin123!")).roles("ADMIN").build(),
            User.withUsername("empleado").password(encoder.encode("Empleado123!")).roles("EMPLEADO").build()
        );
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
            .requestMatchers("/login", "/acceso-denegado", "/css/**", "/js/**", "/images/**", "/error").permitAll()
            .requestMatchers(HttpMethod.POST, "/api/**").hasRole("ADMIN")
            .requestMatchers(HttpMethod.PUT, "/api/**").hasRole("ADMIN")
            .requestMatchers(HttpMethod.DELETE, "/api/**").hasRole("ADMIN")
            .requestMatchers("/api/**").authenticated()
            .requestMatchers(HttpMethod.GET, "/", "/graficos", "/estadisticas", "/reservas-detalle").hasAnyRole("ADMIN","EMPLEADO")
            .requestMatchers(HttpMethod.GET, "/clientes", "/membresias", "/entrenadores", "/reservas").hasAnyRole("ADMIN","EMPLEADO")
            .requestMatchers("/clientes/eliminar/**", "/membresias/eliminar/**",
                             "/entrenadores/eliminar/**", "/reservas/eliminar/**",
                             "/clientes/guardar", "/membresias/guardar",
                             "/entrenadores/guardar", "/reservas/guardar").hasRole("ADMIN")
            .anyRequest().authenticated()
        )
        .formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/", true).permitAll())
        .exceptionHandling(ex -> ex.accessDeniedHandler((request, response, exception) ->
            response.sendRedirect(request.getContextPath() + "/acceso-denegado")))
        .logout(logout -> logout.logoutSuccessUrl("/login?logout").permitAll())
        .httpBasic(Customizer.withDefaults())
        .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**"));
        return http.build();
    }
}
