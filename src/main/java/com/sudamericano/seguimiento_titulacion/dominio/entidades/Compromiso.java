package com.sudamericano.seguimiento_titulacion.dominio.entidades;

import java.time.LocalDate;

public class Compromiso {

	private final Integer idCompromiso;
	private final SesionTutoria sesion;
	private final Matricula matricula;
	private final String responsable;
	private final String descripcion;
	private final LocalDate fechaLimite;
	private final String estado;

	public Compromiso(Integer idCompromiso, SesionTutoria sesion, Matricula matricula, String responsable, String descripcion, LocalDate fechaLimite, String estado) {

		validarParametros(sesion, responsable, descripcion, fechaLimite);

		this.idCompromiso = idCompromiso;
		this.sesion = sesion;
		this.matricula = matricula;
		this.responsable = responsable;
		this.descripcion = descripcion;
		this.fechaLimite = fechaLimite;
		this.estado = estado != null ? estado : "PENDIENTE";
	}

	private void validarParametros(SesionTutoria sesion, String responsable, String descripcion, LocalDate fechaLimite) {
		if (sesion == null) {
			throw new IllegalArgumentException("El campo sesion es obligatorio");
		}
		if (responsable == null || responsable.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo responsable es obligatorio");
		}
		if (descripcion == null || descripcion.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo descripcion es obligatorio");
		}
		if (fechaLimite == null) {
			throw new IllegalArgumentException("El campo fecha limite es obligatorio");
		}
	}

	public Integer getIdCompromiso() {
		return idCompromiso;
	}

	public SesionTutoria getSesion() {
		return sesion;
	}

	public Matricula getMatricula() {
		return matricula;
	}

	public String getResponsable() {
		return responsable;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public LocalDate getFechaLimite() {
		return fechaLimite;
	}

	public String getEstado() {
		return estado;
	}

	@Override
	public String toString() {
		return "Compromiso [idCompromiso=" + idCompromiso + ", responsable=" + responsable + ", descripcion=" + descripcion + ", fechaLimite=" + fechaLimite + ", estado=" + estado + "]";
	}
}
