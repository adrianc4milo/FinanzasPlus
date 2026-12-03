
package com.finanzasplus.service;

import com.finanzasplus.modelo.Cuenta;
import com.finanzasplus.repository.CuentaRepository;
import com.finanzasplus.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaService {

    private final CuentaRepository cuentaRepository;
    private final UsuarioRepository usuarioRepository;

    public CuentaService(CuentaRepository cuentaRepository,
                         UsuarioRepository usuarioRepository) {
        this.cuentaRepository = cuentaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Cuenta registrar(Cuenta cuenta) {

        if (cuenta.getUsuario() == null ||
            !usuarioRepository.existsById(cuenta.getUsuario().getIdUsuario())) {
            throw new RuntimeException("El usuario no existe");
        }

        return cuentaRepository.save(cuenta);
    }

    public List<Cuenta> listarPorUsuario(Integer idUsuario) {
        return cuentaRepository.findByUsuarioIdUsuario(idUsuario);
    }
}
