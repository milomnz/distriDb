package com.camilo.camila.distridb.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class ResultadoDTO {

    private String operacion;
    private Double a;
    private Double b;
    private Double resultado;
}