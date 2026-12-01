package qcuco.tienda.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import qcuco.tienda.dto.CambiarRolDto;
import qcuco.tienda.dto.UsuarioActualizarDto;
import qcuco.tienda.dto.UsuarioDto;
import qcuco.tienda.exception.BadRequestException;
import qcuco.tienda.exception.ResourceNotFoundException;
import qcuco.tienda.model.Usuario;
import qcuco.tienda.model.enums.Rol;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class UsuarioService {
    private final List<Usuario> usuarios = new ArrayList<>();
    @Value("${tienda.admins:}")
    private String administradores;

    // Metodo para buscar un usuario por su ID
    public Usuario buscarPorId(Long id){
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equals(id)) {
                return usuario;
            }
        }
        throw new ResourceNotFoundException("No se ha encontrado el usuario");
    }

    // Buscar un usuario por su UID de Firebase
    public Usuario buscarPorUid(String uid) {
        for (Usuario usuario : usuarios) {
            if (usuario.getUid().equals(uid)) {
                return usuario;
            }
        }
        return null;
    }

    // Crear un usuario nuevo con rol CLIENTE
    public Usuario crearUsuario(String uid, String email) {
        Usuario usuario = new Usuario(
                (long) (usuarios.size() + 1),
                uid,
                email,
                null,
                null,
                null,
                Rol.CLIENTE,
                LocalDate.now()
        );
        usuarios.add(usuario);
        return usuario;
    }

    public Usuario obtenerOCrear(String uid, String email, String nombre) {
        return usuarios.stream().filter(u -> u.getUid().equals(uid)).findFirst().orElseGet(() -> {

            Rol rol = Arrays.stream(administradores.split(","))
                    .map(String::trim).anyMatch(correo -> correo.equalsIgnoreCase(email))
                    ? Rol.ADMIN
                    : Rol.CLIENTE;

            Usuario usuario = new Usuario(
                    (long) (usuarios.size() + 1),
                    uid,
                    email,
                    nombre,
                    null,
                    null,
                    rol,
                    LocalDate.now()
            );
            usuarios.add(usuario);
            return usuario;
        });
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
    public UsuarioDto consultarMiPerfil(Usuario usuario) {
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


    // PUT /api/usuarios/me
    // Modificar el nombre y la direccion de envio
    public UsuarioDto actualizarPerfil(Usuario usuario, UsuarioActualizarDto dto) {
        if (dto == null) {
            throw new BadRequestException("Los datos del usuario son obligatorios.");
        }

        usuario.setNombre(dto.getNombre());
        usuario.setDireccionEnvio(dto.getDireccionEnvio());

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


}
