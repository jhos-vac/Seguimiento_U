package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Derivacion;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.DerivacionJpa;
import com.sudamericano.seguimiento_titulacion.dominio.entidades.Matricula;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.MatriculaJpa;

@Mapper(componentModel = "spring")
public interface IDerivacionJpaMapper {

	Derivacion toDomain(DerivacionJpa entity);

	DerivacionJpa toEntity(Derivacion derivacion);

	@Mapping(target = "paralelo.representante", ignore = true)
	Matricula toDomain(MatriculaJpa entity);

	@Mapping(target = "paralelo.representante", ignore = true)
	MatriculaJpa toEntity(Matricula matricula);
}
