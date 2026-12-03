

package com.finanzasplus.controller;

import com.finanzasplus.dto.LoginRequest;
import com.finanzasplus.dto.RegistroRequest;
import com.finanzasplus.dto.UsuarioRespuesta;
import com.finanzasplus.modelo.Usuario;
import com.finanzasplus.repository.UsuarioRepository;
import com.finanzasplus.service.AuthService;
import com.finanzasplus.dto.LoginRequest;
import com.finanzasplus.dto.RegistroRequest;
import com.finanzasplus.dto.UsuarioRespuesta;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final AuthService authService;

    public UsuarioController(UsuarioRepository usuarioRepository,
                             AuthService authService) {
        this.usuarioRepository = usuarioRepository;
        this.authService = authService;
    }

    // Registrar usuario
    @PostMapping("/registro")
    public String registrar(@RequestBody RegistroRequest datos) {

    Usuario usuario = new Usuario();

    usuario.setNombre(datos.getNombre());
    usuario.setCorreo(datos.getCorreo());
    usuario.setContrasenaHash(datos.getContrasena());

    authService.registrar(usuario);

    return "Usuario registrado correctamente";
}

   @PostMapping("/login")
public UsuarioRespuesta iniciarSesion(@RequestBody LoginRequest datos) {

    Usuario usuario = authService.iniciarSesion(
        datos.getCorreo(),
        datos.getContrasena()
    );

    return new UsuarioRespuesta(
        usuario.getIdUsuario(),
        usuario.getNombre(),
        usuario.getCorreo()
    );
}

    // Consultar todos los usuarios
    @GetMapping
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    // Consultar un usuario por su ID
    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Integer id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    // Actualizar un usuario
    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Integer id,
                              @RequestBody Usuario datos) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setNombre(datos.getNombre());
        usuario.setCorreo(datos.getCorreo());

        return usuarioRepository.save(usuario);
    }
}
