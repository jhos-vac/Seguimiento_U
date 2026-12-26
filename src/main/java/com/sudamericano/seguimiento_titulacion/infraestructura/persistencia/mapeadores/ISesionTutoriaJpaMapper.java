package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.SesionTutoria;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.SesionTutoriaJpa;
import com.sudamericano.seguimiento_titulacion.dominio.entidades.Matricula;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.MatriculaJpa;

@Mapper(componentModel = "spring")
public interface ISesionTutoriaJpaMapper {

	SesionTutoria toDomain(SesionTutoriaJpa entity);

	SesionTutoriaJpa toEntity(SesionTutoria sesionTutoria);

	@Mapping(target = "paralelo.representante", ignore = true)
	Matricula toDomain(MatriculaJpa entity);

	@Mapping(target = "paralelo.representante", ignore = true)
	MatriculaJpa toEntity(Matricula matricula);
}
