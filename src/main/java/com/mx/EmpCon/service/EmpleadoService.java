package com.mx.EmpCon.service;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mx.EmpCon.dao.IEmpleadoDao;
import com.mx.EmpCon.dominio.Contrato;
import com.mx.EmpCon.dominio.Empleado;
import com.mx.EmpCon.dto.EmpleadoRequestDTO;
import com.mx.EmpCon.dto.EmpleadoResponseDTO;

@Service
public class EmpleadoService {

    @Autowired
    private IEmpleadoDao dao;

    @Autowired
    private ModelMapper mapper;

    public List<EmpleadoResponseDTO> listar() {
        return dao.findAll().stream().map(e -> mapper.map(e, EmpleadoResponseDTO.class)).toList();
    }

    public EmpleadoResponseDTO guardar(EmpleadoRequestDTO dto) {
        Empleado empleado = mapper.map(dto, Empleado.class);
        Empleado guardado = dao.save(empleado);
        return mapper.map(guardado, EmpleadoResponseDTO.class);
    }

    public EmpleadoResponseDTO buscar(int id) {
        Empleado e = dao.findById(id).orElseThrow();
        return mapper.map(e, EmpleadoResponseDTO.class);
    }

    public EmpleadoResponseDTO editar(int id, EmpleadoRequestDTO dto) {
        Empleado e = dao.findById(id).orElseThrow();
        e.setNombre(dto.getNombre());
        e.setPuesto(dto.getPuesto());
        e.setDepartamento(dto.getDepartamento());
        e.setEmail(dto.getEmail());
        // Edicion anidada del contrato
        Contrato c = e.getContrato();
        c.setTipo(dto.getContrato().getTipo());
        c.setFechaInicio(dto.getContrato().getFechaInicio());
        c.setSalario(dto.getContrato().getSalario());
        Empleado actualizado = dao.save(e);
        return mapper.map(actualizado, EmpleadoResponseDTO.class);
    }

    public void eliminar(int id) {
        Empleado e = dao.findById(id).orElseThrow();
        dao.delete(e);
    }

    public List<EmpleadoResponseDTO> buscarPorDepartamento(String departamento) {
        return dao.buscarPorDepartamento(departamento).stream().map(e -> mapper.map(e, EmpleadoResponseDTO.class)).toList();
    }

    public EmpleadoResponseDTO buscarPorEmail(String email) {
        Empleado e = dao.buscarPorEmail(email);
        return mapper.map(e, EmpleadoResponseDTO.class);
    }

}