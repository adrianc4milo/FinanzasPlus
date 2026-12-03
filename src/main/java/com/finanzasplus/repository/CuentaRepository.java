
package com.finanzasplus.repository;

import com.finanzasplus.modelo.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CuentaRepository extends JpaRepository<Cuenta, Integer> {

    List<Cuenta> findByUsuarioIdUsuario(Integer idUsuario);

}
