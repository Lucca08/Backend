package com.example.empresaUsuario.Controller;
import com.example.empresaUsuario.Dto.UsuarioCreateDTO;
import com.example.empresaUsuario.Dto.UsuarioResponseDTO;
import com.example.empresaUsuario.Service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController; 



@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criarUsuario(@RequestBody UsuarioCreateDTO dto) {

        UsuarioResponseDTO responseDTO = usuarioService.criarUsuario(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
