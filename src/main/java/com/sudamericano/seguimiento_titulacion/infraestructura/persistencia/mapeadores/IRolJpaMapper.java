package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Rol;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.RolJpa;

@Mapper(componentModel = "spring")
public interface IRolJpaMapper {

	Rol toDomain(RolJpa entity);

	RolJpa toEntity(Rol rol);
}
