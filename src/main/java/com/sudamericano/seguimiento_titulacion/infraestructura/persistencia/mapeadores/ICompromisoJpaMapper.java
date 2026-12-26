package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Compromiso;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.CompromisoJpa;
import com.sudamericano.seguimiento_titulacion.dominio.entidades.Matricula;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.MatriculaJpa;

@Mapper(componentModel = "spring")
public interface ICompromisoJpaMapper {

	Compromiso toDomain(CompromisoJpa entity);

	CompromisoJpa toEntity(Compromiso compromiso);

	@Mapping(target = "paralelo.representante", ignore = true)
	Matricula toDomain(MatriculaJpa entity);

	@Mapping(target = "paralelo.representante", ignore = true)
	MatriculaJpa toEntity(Matricula matricula);
}
