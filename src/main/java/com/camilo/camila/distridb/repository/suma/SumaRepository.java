package com.camilo.camila.distridb.repository.suma;

import com.camilo.camila.distridb.model.Operacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;
@Repository
public interface SumaRepository extends JpaRepository<Operacion, Long> {
    @Procedure(procedureName = "sp_suma")
    Double ejecutarOperacion(Double a, Double b);
}

