package com.camilo.camila.distridb.repository.division;

import com.camilo.camila.distridb.model.Operacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DivisionRepository extends JpaRepository<Operacion, Long> {

    @Procedure(procedureName = "sp_division")
    Double ejecutarOperacion(Double a, Double b);
}
