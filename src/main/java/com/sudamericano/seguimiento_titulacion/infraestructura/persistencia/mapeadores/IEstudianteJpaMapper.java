package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Estudiante;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.EstudianteJpa;

@Mapper(componentModel = "spring")
public interface IEstudianteJpaMapper {

	Estudiante toDomain(EstudianteJpa entity);

	EstudianteJpa toEntity(Estudiante estudiante);
}
