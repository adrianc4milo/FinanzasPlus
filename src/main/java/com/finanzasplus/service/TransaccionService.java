

package com.finanzasplus.service;

import com.finanzasplus.modelo.Transaccion;
import com.finanzasplus.modelo.Cuenta;
import com.finanzasplus.repository.TransaccionRepository;
import com.finanzasplus.repository.CuentaRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransaccionService {

    private final TransaccionRepository transaccionRepository;
    private final CuentaRepository cuentaRepository;

    public TransaccionService(TransaccionRepository transaccionRepository,
                              CuentaRepository cuentaRepository) {
        this.transaccionRepository = transaccionRepository;
        this.cuentaRepository = cuentaRepository;
    }

    // REGISTRAR INGRESO O GASTO
    @Transactional
    public Transaccion registrar(Transaccion transaccion) {

        if (transaccion.getMonto() == null ||
            transaccion.getMonto().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("El monto debe ser mayor que cero.");
        }

        Integer idCuenta = transaccion.getCuenta().getIdCuenta();

        Cuenta cuenta = cuentaRepository.findById(idCuenta)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada."));

        BigDecimal saldo = cuenta.getSaldoInicial();

        if (transaccion.getTipoTransaccion().equalsIgnoreCase("INGRESO")) {
            saldo = saldo.add(transaccion.getMonto());

        } else if (transaccion.getTipoTransaccion().equalsIgnoreCase("GASTO")) {
            saldo = saldo.subtract(transaccion.getMonto());

        } else {
            throw new RuntimeException("Tipo de transacción no válido.");
        }

        cuenta.setSaldoInicial(saldo);
        cuentaRepository.save(cuenta);

        transaccion.setCuenta(cuenta);

        return transaccionRepository.save(transaccion);
    }

    // CONSULTAR MOVIMIENTOS POR CUENTA
    public List<Transaccion> listarPorCuenta(Integer idCuenta) {
        return transaccionRepository.findByCuentaIdCuenta(idCuenta);
    }

    // ELIMINAR TRANSACCIÓN Y REVERTIR EL SALDO
    @Transactional
    public void eliminar(Integer id) {

        Transaccion transaccion = transaccionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transacción no encontrada."));

        Cuenta cuenta = cuentaRepository.findById(
                transaccion.getCuenta().getIdCuenta()
        ).orElseThrow(() -> new RuntimeException("Cuenta no encontrada."));

        BigDecimal saldo = cuenta.getSaldoInicial();

        if (transaccion.getTipoTransaccion().equalsIgnoreCase("INGRESO")) {
            saldo = saldo.subtract(transaccion.getMonto());

        } else if (transaccion.getTipoTransaccion().equalsIgnoreCase("GASTO")) {
            saldo = saldo.add(transaccion.getMonto());
        }

        cuenta.setSaldoInicial(saldo);
        cuentaRepository.save(cuenta);

        transaccionRepository.delete(transaccion);
    }
}

