package qcuco.tienda.config;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import qcuco.tienda.model.Usuario;
import qcuco.tienda.service.UsuarioService;

import java.io.IOException;
import java.util.List;

public class FirebaseTokenFilter extends OncePerRequestFilter {

    private final List<String> admins;
    private final UsuarioService usuarioService;

    public FirebaseTokenFilter(List<String> admins, UsuarioService usuarioService) {
        this.admins = admins;
        this.usuarioService = usuarioService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {

            FirebaseToken token = null;

            /*Primero verificamos que el token está bien y funciona, si no funciona pero la ruta es pública se puede acceder
            igualmente. Si el usuario esta autenticado se guarda*/
            try {
                token = FirebaseAuth.getInstance().verifyIdToken(header.substring(7));
            } catch (FirebaseAuthException | IllegalArgumentException e) {
                SecurityContextHolder.clearContext();
            }

            if (token != null) {
                try {
                    // El rol lo da teniendo en cuenta si el correo está en tienda.admins(application.properties) o no
                    String rol = esAdmin(token.getEmail()) ? "ROLE_ADMIN" : "ROLE_CLIENTE";

                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            token, null, List.of(new SimpleGrantedAuthority(rol)));

                    SecurityContextHolder.getContext().setAuthentication(auth);

                    // Guardamos el usuario para UsuarioActualService
                    Usuario usuario = usuarioService.obtenerOCrear(
                            token.getUid(), token.getEmail(), token.getName());
                    request.setAttribute("usuario", usuario);

                } catch (Exception e) {
                    SecurityContextHolder.clearContext();
                    response.sendError(500, "Error al cargar el usuario");
                    return;
                }
            }
        }

        chain.doFilter(request, response);
    }

    private boolean esAdmin(String email) {
        if (email == null) {
            return false;
        }
        for (String admin : admins) {
            if (admin.trim().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }
}