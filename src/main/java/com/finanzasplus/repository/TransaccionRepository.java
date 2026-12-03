
package com.finanzasplus.repository;

import com.finanzasplus.modelo.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransaccionRepository extends JpaRepository<Transaccion, Integer> {

    List<Transaccion> findByCuentaIdCuenta(Integer idCuenta);

}
