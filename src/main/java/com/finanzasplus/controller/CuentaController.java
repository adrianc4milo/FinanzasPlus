
package com.finanzasplus.controller;

import com.finanzasplus.modelo.Cuenta;
import com.finanzasplus.service.CuentaService;
import com.finanzasplus.repository.CuentaRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
@CrossOrigin
public class CuentaController {

    private final CuentaService cuentaService;
    private final CuentaRepository cuentaRepository;

    public CuentaController(CuentaService cuentaService,
                            CuentaRepository cuentaRepository) {
        this.cuentaService = cuentaService;
        this.cuentaRepository = cuentaRepository;
    }

    // Registrar una cuenta
    @PostMapping
    public Cuenta registrar(@RequestBody Cuenta cuenta) {
        return cuentaService.registrar(cuenta);
    }

    // Consultar todas las cuentas
    @GetMapping
    public List<Cuenta> listar() {
        return cuentaRepository.findAll();
    }

    // Consultar cuentas de un usuario
    @GetMapping("/usuario/{idUsuario}")
    public List<Cuenta> listarPorUsuario(@PathVariable Integer idUsuario) {
        return cuentaService.listarPorUsuario(idUsuario);
    }

    // Actualizar una cuenta
    @PutMapping("/{id}")
    public Cuenta actualizar(@PathVariable Integer id,
                             @RequestBody Cuenta datos) {

        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        cuenta.setNombre(datos.getNombre());
        cuenta.setTipoCuenta(datos.getTipoCuenta());
        cuenta.setMoneda(datos.getMoneda());
        cuenta.setSaldoInicial(datos.getSaldoInicial());
        cuenta.setDescripcion(datos.getDescripcion());

        return cuentaRepository.save(cuenta);
    }

    // Eliminar una cuenta
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {

        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        cuentaRepository.delete(cuenta);

        return "Cuenta eliminada correctamente";
    }
}
