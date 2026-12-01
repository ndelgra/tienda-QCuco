package qcuco.tienda.service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import qcuco.tienda.exception.BadRequestException;
import qcuco.tienda.exception.UnauthorizedException;
import qcuco.tienda.model.Usuario;

@Service
public class UsuarioActualService {

    private final HttpServletRequest request;

    public UsuarioActualService(HttpServletRequest request) {
        this.request = request;
    }

    // Obtener el usuario autenticado
    public Usuario obtener() {
        Usuario usuario = (Usuario) request.getAttribute("usuario");

        if (usuario == null) {
            throw new UnauthorizedException("Debes iniciar sesión");
        }

        return usuario;
    }
}