package com.camilo.camila.distridb.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SolicitudDTO {

    private String operacion; // "suma", "resta", "multiplicacion", "division"
    private Double a;
    private Double b;
}
