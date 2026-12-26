package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.PeriodoAcademico;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.PeriodoAcademicoJpa;

@Mapper(componentModel = "spring")
public interface IPeriodoAcademicoJpaMapper {

	PeriodoAcademico toDomain(PeriodoAcademicoJpa entity);

	PeriodoAcademicoJpa toEntity(PeriodoAcademico periodoAcademico);
}
