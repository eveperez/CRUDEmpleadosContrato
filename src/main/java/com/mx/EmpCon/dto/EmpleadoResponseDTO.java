package com.mx.EmpCon.dto;

import lombok.Data;

@Data
public class EmpleadoResponseDTO {

    private String nombre;
    private String puesto;
    private String departamento;
    private String email;
    private ContratoResponseDTO contrato;

}