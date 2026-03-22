package com.mx.EmpCon.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration //Le dice a Spring que esta clase contiene configuraciones
public class ModelMapperConfig {

    @Bean // Registra el ModelMapper como un componente de Spring para que se pueda inyectarlo
    ModelMapper modelMapper() {
        return new ModelMapper();
    }

}