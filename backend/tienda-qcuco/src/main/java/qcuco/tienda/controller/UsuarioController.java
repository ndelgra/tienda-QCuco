package qcuco.tienda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import qcuco.tienda.dto.UsuarioActualizarDto;
import qcuco.tienda.dto.UsuarioDto;
import qcuco.tienda.service.UsuarioActualService;
import qcuco.tienda.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioActualService usuarioActualService;

    public UsuarioController(UsuarioService usuarioService,  UsuarioActualService usuarioActualService) {
        this.usuarioService = usuarioService;
        this.usuarioActualService = usuarioActualService;
    }

    // Obtener los datos del usuario autenticado
    @GetMapping("/me")
    public ResponseEntity<UsuarioDto> consultarMiUsuario() {
       UsuarioDto usuario = usuarioService.consultarMiPerfil(usuarioActualService.obtener());

       return ResponseEntity.ok(usuario);
    }

    @PutMapping("/me")
    public ResponseEntity<UsuarioDto> actualizarMiUsuario(
            @RequestBody UsuarioActualizarDto dto) {

        UsuarioDto usuario = usuarioService.actualizarPerfil(usuarioActualService.obtener(), dto);

        return  ResponseEntity.ok(usuario);
    }


}
