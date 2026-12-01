package qcuco.tienda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import qcuco.tienda.dto.UsuarioActualizarDto;
import qcuco.tienda.dto.UsuarioDto;
import qcuco.tienda.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Obtener los datos del usuario autenticado
    /*@GetMapping("/me")        // PENDIENTE
    public ResponseEntity<UsuarioDto> consultarMiUsuario() {
        return null;
    }*/

    /*@PutMapping("/me")        // PENDIENTE
    public ResponseEntity<UsuarioDto> actualizarMiUsuario(
            @RequestBody UsuarioActualizarDto dto) {
        return null;
    }*/


}
