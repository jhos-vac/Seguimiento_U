package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.SesionTutoriaJpa;

public interface ISesionTutoriaJpaRepositorio extends JpaRepository<SesionTutoriaJpa, Integer> {

}
