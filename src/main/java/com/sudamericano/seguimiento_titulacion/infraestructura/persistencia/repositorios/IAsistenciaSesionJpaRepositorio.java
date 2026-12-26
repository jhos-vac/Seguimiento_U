package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.AsistenciaSesionId;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.AsistenciaSesionJpa;

public interface IAsistenciaSesionJpaRepositorio extends JpaRepository<AsistenciaSesionJpa, AsistenciaSesionId> {

}
