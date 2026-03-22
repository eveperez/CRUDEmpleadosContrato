package com.mx.EmpCon.dto;

import lombok.Data;

// Son los datos que se devuelven al cliente

@Data
public class ContratoResponseDTO {

    private String tipo;
    private String fechaInicio;
    private double salario;

}