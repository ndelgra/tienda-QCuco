package qcuco.tienda.config;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

public class FirebaseTokenFilter extends OncePerRequestFilter {

    private final List<String> admins;

    public FirebaseTokenFilter(List<String> admins) {
        this.admins = admins;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {
            try {
                FirebaseToken token = FirebaseAuth.getInstance().verifyIdToken(header.substring(7));

                // El rol lo da teniendo en cuenta si el correo está en tienda.admins(application.properties) o no
                String rol = esAdmin(token.getEmail()) ? "ROLE_ADMIN" : "ROLE_CLIENTE";

                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                        token, null, List.of(new SimpleGrantedAuthority(rol)));

                SecurityContextHolder.getContext().setAuthentication(auth);

            } catch (Exception e) {
                SecurityContextHolder.clearContext();
                response.sendError(401, "Token no válido o caducado");
                return;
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