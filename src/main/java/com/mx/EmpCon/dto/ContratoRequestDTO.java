package com.mx.EmpCon.dto;

import lombok.Data;

// Son los datos que llegan desde Postman, sin ID porque se genera autoaticamente 
@Data
public class ContratoRequestDTO {

    private String tipo;
    private String fechaInicio;
    private double salario;

}