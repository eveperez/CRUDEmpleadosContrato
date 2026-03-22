package com.mx.EmpCon.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.mx.EmpCon.dominio.Empleado;

@Repository
public interface IEmpleadoDao extends JpaRepository<Empleado, Integer> {

    // Metodo que retorna una lista
    @Query(value = "SELECT * FROM EMPLEADOS_DB WHERE UPPER(DEPARTAMENTO) = UPPER(:departamento)", nativeQuery = true)
    List<Empleado> buscarPorDepartamento(@Param("departamento") String departamento);

    // Metodo que retorna un solo objeto
    @Query(value = "SELECT * FROM EMPLEADOS_DB WHERE UPPER(EMAIL) = UPPER(:email)", nativeQuery = true)
    Empleado buscarPorEmail(@Param("email") String email);

}