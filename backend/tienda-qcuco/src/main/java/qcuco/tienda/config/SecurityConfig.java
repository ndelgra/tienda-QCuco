package qcuco.tienda.config;

import jakarta.servlet.DispatcherType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import qcuco.tienda.service.UsuarioService;

import java.util.List;

@Configuration
public class SecurityConfig {

    // Correos de los administradores (application.properties tienda.admins)
    @Value("${tienda.admins:}")
    private List<String> admins;

    private final UsuarioService usuarioService;

    public SecurityConfig(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable());

        http.authorizeHttpRequests(auth -> {
            // Esto permite que salgan errores más específicos y no solo 401
            auth.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll();
            // Permitimos las rutas siguientes como públicas
            auth.requestMatchers(HttpMethod.GET, "/api/categorias/**", "/api/productos/**").permitAll();
            // Rutas solo de administrador
            auth.requestMatchers("/api/admin/**").hasRole("ADMIN");
            auth.anyRequest().authenticated();
        });

        http.exceptionHandling(ex -> {
            ex.authenticationEntryPoint((request, response, exception) ->
                    response.sendError(HttpStatus.UNAUTHORIZED.value()));
            ex.accessDeniedHandler((request, response, exception) ->
                    response.sendError(HttpStatus.FORBIDDEN.value()));
        });

        http.addFilterBefore(new FirebaseTokenFilter(admins, usuarioService),
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}