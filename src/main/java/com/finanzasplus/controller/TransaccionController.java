
package com.finanzasplus.controller;

import com.finanzasplus.modelo.Transaccion;
import com.finanzasplus.repository.TransaccionRepository;
import com.finanzasplus.service.TransaccionService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transacciones")
@CrossOrigin
public class TransaccionController {

    private final TransaccionService transaccionService;
    private final TransaccionRepository transaccionRepository;

    public TransaccionController(TransaccionService transaccionService,
                                 TransaccionRepository transaccionRepository) {
        this.transaccionService = transaccionService;
        this.transaccionRepository = transaccionRepository;
    }

    // Registrar un ingreso o gasto
    @PostMapping
    public Transaccion registrar(@RequestBody Transaccion transaccion) {
        return transaccionService.registrar(transaccion);
    }

    // Consultar todas las transacciones
    @GetMapping
    public List<Transaccion> listar() {
        return transaccionRepository.findAll();
    }

    // Consultar transacciones de una cuenta
    @GetMapping("/cuenta/{idCuenta}")
    public List<Transaccion> listarPorCuenta(@PathVariable Integer idCuenta) {
        return transaccionService.listarPorCuenta(idCuenta);
    }

    // Actualizar una transacción
    @PutMapping("/{id}")
    public Transaccion actualizar(@PathVariable Integer id,
                                  @RequestBody Transaccion datos) {

        Transaccion transaccion = transaccionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transacción no encontrada"));

        transaccion.setTipoTransaccion(datos.getTipoTransaccion());
        transaccion.setMonto(datos.getMonto());
        transaccion.setFecha(datos.getFecha());
        transaccion.setDescripcion(datos.getDescripcion());
        transaccion.setCuenta(datos.getCuenta());
        transaccion.setCategoria(datos.getCategoria());

        return transaccionRepository.save(transaccion);
    }

    // Eliminar una transacción
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {

    transaccionService.eliminar(id);

    return "Transacción eliminada correctamente";
}
}
