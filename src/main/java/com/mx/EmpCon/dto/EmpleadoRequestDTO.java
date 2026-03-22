package com.mx.EmpCon.dto;

import lombok.Data;

@Data
public class EmpleadoRequestDTO {

    private String nombre;
    private String puesto;
    private String departamento;
    private String email;
    private ContratoRequestDTO contrato;

}