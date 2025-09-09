package com.uade.tpo.marketplace.controllers.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutHandler;

import com.uade.tpo.marketplace.entity.Role;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

import lombok.RequiredArgsConstructor;
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

        private final JwtAuthenticationFilter jwtAuthFilter;
        private final AuthenticationProvider authenticationProvider;

         @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(req -> req
                // endpoints públicos
                .requestMatchers("/api/v1/auth/**").permitAll()
                .requestMatchers("/error/**").permitAll()

                // Solo ADMIN
                .requestMatchers("/admin/**").hasRole("ADMIN")
                // gestión de usuarios -> solo ADMIN
                .requestMatchers("/usuarios/**").hasRole("ADMIN")

                // cualquiera puede ver
                .requestMatchers(HttpMethod.GET, "/productos/*/imagenes/**").permitAll()
                // solo ADMIN y VENDEDOR pueden agregar/modificar/eliminar
                .requestMatchers(HttpMethod.POST, "/productos/*/imagenes/**").hasAnyRole("ADMIN", "VENDEDOR")
                .requestMatchers(HttpMethod.PUT, "/productos/*/imagenes/**").hasAnyRole("ADMIN", "VENDEDOR")
                .requestMatchers(HttpMethod.DELETE, "/productos/*/imagenes/**").hasAnyRole("ADMIN", "VENDEDOR")
                // Productos:
                // ver -> todos los roles (ADMIN, VENDEDOR, CLIENTE)
                .requestMatchers(HttpMethod.GET, "/productos/stock").permitAll()
                .requestMatchers(HttpMethod.GET, "/productos/marca/*").permitAll()
                .requestMatchers(HttpMethod.GET, "/productos/categoria/*").permitAll()
                .requestMatchers(HttpMethod.GET, "/productos/*").permitAll()
                .requestMatchers(HttpMethod.GET, "/productos/**").hasAnyRole("ADMIN", "VENDEDOR")
                // crear, actualizar, eliminar -> ADMIN y VENDEDOR
                .requestMatchers(HttpMethod.POST, "/productos/**").hasAnyRole("ADMIN", "VENDEDOR")
                .requestMatchers(HttpMethod.PUT, "/productos/**").hasAnyRole("ADMIN", "VENDEDOR")
                .requestMatchers(HttpMethod.DELETE, "/productos/**").hasAnyRole("ADMIN", "VENDEDOR")

                // Categorías y Marcas:
                .requestMatchers(HttpMethod.POST, "/categories/**").hasAnyRole("ADMIN", "VENDEDOR")
                .requestMatchers(HttpMethod.PUT, "/categories/**").hasAnyRole("ADMIN", "VENDEDOR")
                .requestMatchers(HttpMethod.DELETE, "/categories/**").hasAnyRole("ADMIN", "VENDEDOR")
                // todos pueden ver
                .requestMatchers(HttpMethod.GET, "/categories/**").hasAnyRole("ADMIN", "VENDEDOR", "CLIENTE")
                .requestMatchers(HttpMethod.GET, "/marcas/**").hasAnyRole("ADMIN", "VENDEDOR", "CLIENTE")

                // Carrito:
                // solo CLIENTE puede manipular su carrito
                .requestMatchers("/carrito/**").hasRole("CLIENTE")

                // Órdenes:
                .requestMatchers(HttpMethod.GET, "/ordenes/admin/todas").hasAnyRole("VENDEDOR","ADMIN")
                .requestMatchers(HttpMethod.POST, "/ordenes/**").hasAnyRole("CLIENTE","VENDEDOR","ADMIN")
                .requestMatchers(HttpMethod.GET, "/ordenes/**").hasAnyRole("CLIENTE","VENDEDOR","ADMIN")
                .requestMatchers(HttpMethod.PUT,"/ordenes").hasAnyRole("VENDEDOR","ADMIN")
                .requestMatchers(HttpMethod.DELETE,"/ordenes").hasAnyRole("VENDEDOR","ADMIN")
                // Pagos:
                // CLIENTE -> iniciar y ver sus pagos
                .requestMatchers(HttpMethod.POST, "/pagos/orden/*/iniciar").hasRole("CLIENTE")
                .requestMatchers(HttpMethod.GET, "/pagos/orden/*").hasRole("CLIENTE")
                .requestMatchers(HttpMethod.GET, "/pagos").hasRole("CLIENTE")
                .requestMatchers(HttpMethod.POST, "/pagos/orden/*/aprobar").hasAnyRole("CLIENTE")
                .requestMatchers(HttpMethod.POST, "/pagos/orden/*/rechazar").hasAnyRole("CLIENTE")

                // si querés que ADMIN/ VENDEDOR puedan consultar todos los pagos (extra)
                .requestMatchers(HttpMethod.GET, "/pagos/**").hasAnyRole("ADMIN","VENDEDOR")
                // Direcciones:
                .requestMatchers(HttpMethod.GET, "/direcciones/**").hasAnyRole("CLIENTE", "VENDEDOR", "ADMIN")
                .requestMatchers(HttpMethod.POST, "/direcciones/**").hasRole("CLIENTE")
                .requestMatchers(HttpMethod.PUT, "/direcciones/**").hasRole("CLIENTE")
                .requestMatchers(HttpMethod.DELETE, "/direcciones/**").hasAnyRole("CLIENTE","ADMIN")
                // cualquier otra request requiere autenticación
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authenticationProvider(authenticationProvider)
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}