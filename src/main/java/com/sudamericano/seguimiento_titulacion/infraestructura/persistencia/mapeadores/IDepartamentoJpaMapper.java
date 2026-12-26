package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Departamento;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.DepartamentoJpa;

@Mapper(componentModel = "spring")
public interface IDepartamentoJpaMapper {

	Departamento toDomain(DepartamentoJpa entity);

	DepartamentoJpa toEntity(Departamento departamento);
}
