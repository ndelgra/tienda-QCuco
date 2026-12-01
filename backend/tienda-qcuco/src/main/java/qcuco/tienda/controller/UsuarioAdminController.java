package qcuco.tienda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import qcuco.tienda.dto.CambiarRolDto;
import qcuco.tienda.dto.UsuarioDto;
import qcuco.tienda.service.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/api/admin/usuarios")
public class UsuarioAdminController {

    private final UsuarioService usuarioService;

    public UsuarioAdminController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Listar todos los usuarios
    @GetMapping
    public ResponseEntity<List<UsuarioDto>> listar() {
        List<UsuarioDto> usuarios = usuarioService.listar();
        return ResponseEntity.ok(usuarios);
    }

    // Cambiar el rol de un usuario
    @PutMapping("/{id}/rol")
    public ResponseEntity<UsuarioDto> cambiarRol(
            @PathVariable Long id,
            @RequestBody CambiarRolDto dto) {
        UsuarioDto usuario = usuarioService.cambiarRol(id, dto);
        return ResponseEntity.ok(usuario);
    }
}
