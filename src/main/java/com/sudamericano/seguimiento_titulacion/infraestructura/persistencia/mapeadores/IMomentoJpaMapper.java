package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Momento;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.MomentoJpa;

@Mapper(componentModel = "spring")
public interface IMomentoJpaMapper {

	Momento toDomain(MomentoJpa entity);

	MomentoJpa toEntity(Momento momento);
}
