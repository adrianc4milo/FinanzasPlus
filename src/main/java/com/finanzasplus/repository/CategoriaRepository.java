
package com.finanzasplus.repository;

import com.finanzasplus.modelo.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    List<Categoria> findByUsuarioIdUsuario(Integer idUsuario);

    List<Categoria> findByUsuarioIsNull();

}
