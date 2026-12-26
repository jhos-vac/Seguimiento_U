package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.RegistroAcademico;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.RegistroAcademicoJpa;
import com.sudamericano.seguimiento_titulacion.dominio.entidades.Matricula;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.MatriculaJpa;

@Mapper(componentModel = "spring")
public interface IRegistroAcademicoJpaMapper {

	RegistroAcademico toDomain(RegistroAcademicoJpa entity);

	RegistroAcademicoJpa toEntity(RegistroAcademico registroAcademico);

	@Mapping(target = "paralelo.representante", ignore = true)
	Matricula toDomain(MatriculaJpa entity);

	@Mapping(target = "paralelo.representante", ignore = true)
	MatriculaJpa toEntity(Matricula matricula);
}
