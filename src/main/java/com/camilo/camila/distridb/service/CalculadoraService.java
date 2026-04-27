package com.camilo.camila.distridb.service;

import com.camilo.camila.distridb.dto.ResultadoDTO;
import com.camilo.camila.distridb.dto.SolicitudDTO;
import com.camilo.camila.distridb.model.Operacion;
import com.camilo.camila.distridb.repository.division.DivisionRepository;
import com.camilo.camila.distridb.repository.multiplicacion.MultiplicacionRepository;
import com.camilo.camila.distridb.repository.resta.RestaRepository;
import com.camilo.camila.distridb.repository.suma.SumaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class CalculadoraService {

    @Autowired private SumaRepository sumaRepository;
    @Autowired private RestaRepository restaRepository;
    @Autowired private MultiplicacionRepository multiplicacionRepository;
    @Autowired private DivisionRepository divisionRepository;

    public ResultadoDTO calcular(SolicitudDTO solicitud) {

        Double a = solicitud.getA();
        Double b = solicitud.getB();
        String operacion = solicitud.getOperacion();

        // Validaciones de casos borde
        if (a == null || b == null) {
            throw new IllegalArgumentException("Los operandos no pueden ser nulos");
        }
        if (operacion == null || operacion.isBlank()) {
            throw new IllegalArgumentException("La operación no puede estar vacía");
        }
        if (operacion.equals("division") && b == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }

        Double resultado = switch (operacion.toLowerCase()) {
            case "suma"           -> sumaRepository.ejecutarOperacion(a, b);
            case "resta"          -> restaRepository.ejecutarOperacion(a, b);
            case "multiplicacion" -> multiplicacionRepository.ejecutarOperacion(a, b);
            case "division"       -> divisionRepository.ejecutarOperacion(a, b);
            default -> throw new IllegalArgumentException("Operación no reconocida: " + operacion);
        };

        return new ResultadoDTO(operacion, a, b, resultado);
    }
    public List<Operacion> obtenerConsolidado() {
        List<Operacion> consolidado = new ArrayList<>();
        consolidado.addAll(sumaRepository.findAll());
        consolidado.addAll(restaRepository.findAll());
        consolidado.addAll(multiplicacionRepository.findAll());
        consolidado.addAll(divisionRepository.findAll());
        // El comparator permite que llegue ordenado por fechas
        consolidado.sort(Comparator.comparing(Operacion::getCreadoEn));
        return consolidado;
    }
}