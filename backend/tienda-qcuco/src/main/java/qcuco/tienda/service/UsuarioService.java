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
import java.util.concurrent.atomic.AtomicLong;

// Servicio encargado de gestionar los usuarios

@Service
public class UsuarioService {
    private final List<Usuario> usuarios = new ArrayList<>();
    private final AtomicLong siguienteId = new AtomicLong();

    @Value("${tienda.admins:}")
    private String administradores;

    // Buscar un usuario por su ID
    public Usuario buscarPorId(Long id){
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equals(id)) {
                return usuario;
            }
        }
        throw new ResourceNotFoundException("No se ha encontrado el usuario");
    }

    // Buscar un usuario por su UID o creamos uno si no existe
    public Usuario obtenerOCrear(String uid, String email, String nombre) {
        return usuarios.stream().filter(u -> u.getUid().equals(uid)).findFirst().orElseGet(() -> {

            Rol rol = Arrays.stream(administradores.split(","))
                    .map(String::trim).anyMatch(correo -> correo.equalsIgnoreCase(email))
                    ? Rol.ADMIN
                    : Rol.CLIENTE;

            Usuario usuario = new Usuario(
                    siguienteId.getAndIncrement(),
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

        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new BadRequestException("El nombre es obligatorio.");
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
