package com.sudamericano.seguimiento_titulacion.dominio.entidades;

import java.time.LocalDate;

public class PeriodoAcademico {

	private final Integer idPeriodo;
	private final String nombre;
	private final LocalDate fechaInicio;
	private final LocalDate fechaFin;
	private final Boolean activo;

	public PeriodoAcademico(Integer idPeriodo, String nombre, LocalDate fechaInicio, LocalDate fechaFin, Boolean activo) {

		validarParametros(nombre, fechaInicio, fechaFin);
		if (!fechaFin.isAfter(fechaInicio)) {
			throw new IllegalArgumentException("La fecha de fin debe ser posterior a la de inicio");
		}

		this.idPeriodo = idPeriodo;
		this.nombre = nombre;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.activo = activo != null ? activo : false;
	}

	private void validarParametros(String nombre, LocalDate fechaInicio, LocalDate fechaFin) {
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
		if (fechaInicio == null) {
			throw new IllegalArgumentException("El campo fecha inicio es obligatorio");
		}
		if (fechaFin == null) {
			throw new IllegalArgumentException("El campo fecha fin es obligatorio");
		}
	}

	public Integer getIdPeriodo() {
		return idPeriodo;
	}

	public String getNombre() {
		return nombre;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public Boolean getActivo() {
		return activo;
	}

	@Override
	public String toString() {
		return "PeriodoAcademico [idPeriodo=" + idPeriodo + ", nombre=" + nombre + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", activo=" + activo + "]";
	}
}
