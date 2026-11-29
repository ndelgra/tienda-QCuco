package qcuco.tienda.service;

import org.springframework.stereotype.Service;
import qcuco.tienda.dto.CambiarRolDto;
import qcuco.tienda.dto.UsuarioDto;
import qcuco.tienda.exception.BadRequestException;
import qcuco.tienda.exception.ResourceNotFoundException;
import qcuco.tienda.model.Usuario;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {
    private final List<Usuario> usuarios = new ArrayList<>();

    // Metodo para buscar un usuario por su ID
    public Usuario buscarPorId(Long id){
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equals(id)) {
                return usuario;
            }
        }
        throw new ResourceNotFoundException("No se ha encontrado el usuario");
    }

    // GET /api/admin/usuarios
    // Listar todos los usuarios
    public List<UsuarioDto> listar() {
        List<UsuarioDto> resultado  = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            UsuarioDto dto = new UsuarioDto(
                    usuario.getId(),
                    usuario.getEmail(),
                    usuario.getNombre(),
                    usuario.getApellidos(),
                    usuario.getDireccionEnvio(),
                    usuario.getRol(),
                    usuario.getFechaAlta()
            );
            resultado.add(dto);
        }
        return resultado;
    }

    // PUT /api/admin/usuarios/{id}/rol
    // Cambiar el rol de un usuario
    public UsuarioDto cambiarRol(Long id, CambiarRolDto dto) {
        if (dto == null || dto.getRol() == null) {
            throw new BadRequestException("El rol es obligatorio.");
        }

        Usuario usuario = buscarPorId(id);
        usuario.setRol(dto.getRol());

        return new UsuarioDto(
                usuario.getId(),
                usuario.getEmail(),
                usuario.getNombre(),
                usuario.getApellidos(),
                usuario.getDireccionEnvio(),
                usuario.getRol(),
                usuario.getFechaAlta()
        );
    }

    // GET /api/usuarios/me
    // Obtener los datos del usuario autenticado
    // Pendiente: implementar cuando esté preparado el filtro de Firebase

}
