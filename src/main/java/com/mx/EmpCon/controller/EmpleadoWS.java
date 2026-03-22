package com.mx.EmpCon.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mx.EmpCon.dto.EmpleadoRequestDTO;
import com.mx.EmpCon.dto.EmpleadoResponseDTO;
import com.mx.EmpCon.service.EmpleadoService;

@RestController
@RequestMapping("empleados")
public class EmpleadoWS {

    @Autowired
    private EmpleadoService service;

    @GetMapping
    public ResponseEntity<?> listar() {
        List<EmpleadoResponseDTO> lista = service.listar();
        if (lista.isEmpty())
            return ResponseEntity.status(404).body("No hay empleados registrados");
        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody EmpleadoRequestDTO dto) {
        return ResponseEntity.status(201).body(service.guardar(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable int id) {
        try {
            return ResponseEntity.ok(service.buscar(id));
        } catch (Exception e) {
            return ResponseEntity.status(404).body("No se encontro el empleado con ese id");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable int id, @RequestBody EmpleadoRequestDTO dto) {
        try {
            return ResponseEntity.ok(service.editar(id, dto));
        } catch (Exception e) {
            return ResponseEntity.status(404).body("No se encontro el empleado con ese id");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        try {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(404).body("No se encontro el empleado con ese id:");
        }
    }

    @GetMapping("/departamento/{departamento}")
    public ResponseEntity<?> buscarPorDepartamento(@PathVariable String departamento) {
        List<EmpleadoResponseDTO> lista = service.buscarPorDepartamento(departamento);
        if (lista.isEmpty())
            return ResponseEntity.status(404).body("No se encontraron empleados en ese departamento");
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> buscarPorEmail(@PathVariable String email) {
        try {
            return ResponseEntity.ok(service.buscarPorEmail(email));
        } catch (Exception e) {
            return ResponseEntity.status(404).body("No se encontro el empleado con ese email");
        }
    }

}