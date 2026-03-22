package com.mx.EmpCon.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mx.EmpCon.dominio.Contrato;

@Repository
public interface IContratoDao extends JpaRepository<Contrato, Integer> {

}