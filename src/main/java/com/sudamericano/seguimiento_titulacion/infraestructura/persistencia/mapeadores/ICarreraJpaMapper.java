package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Carrera;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.CarreraJpa;

@Mapper(componentModel = "spring")
public interface ICarreraJpaMapper {

	Carrera toDomain(CarreraJpa entity);

	CarreraJpa toEntity(Carrera carrera);
}
