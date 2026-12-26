package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "asistencia_sesion")
public class AsistenciaSesionJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private AsistenciaSesionId id = new AsistenciaSesionId();

	@MapsId("idSesion")
	@ManyToOne
	@JoinColumn(name = "id_sesion")
	@OnDelete(action = OnDeleteAction.CASCADE)
	private SesionTutoriaJpa sesion;

	@MapsId("idMatricula")
	@ManyToOne
	@JoinColumn(name = "id_matricula")
	private MatriculaJpa matricula;

	@Column(name = "asistio", nullable = false)
	private Boolean asistio;

	@Column(name = "observacion", length = 200)
	private String observacion;
}
