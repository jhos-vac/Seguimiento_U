package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.AsistenciaSesion;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.AsistenciaSesionJpa;
import com.sudamericano.seguimiento_titulacion.dominio.entidades.Matricula;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.MatriculaJpa;

@Mapper(componentModel = "spring")
public interface IAsistenciaSesionJpaMapper {

	AsistenciaSesion toDomain(AsistenciaSesionJpa entity);

	@Mapping(target = "id", ignore = true)
	AsistenciaSesionJpa toEntity(AsistenciaSesion asistenciaSesion);

	@Mapping(target = "paralelo.representante", ignore = true)
	Matricula toDomain(MatriculaJpa entity);

	@Mapping(target = "paralelo.representante", ignore = true)
	MatriculaJpa toEntity(Matricula matricula);
}
