package com.sudamericano.seguimiento_titulacion.dominio.entidades;

import java.time.LocalDate;

public class Momento {

	private final Integer idMomento;
	private final PeriodoAcademico periodo;
	private final Short numero;
	private final LocalDate fechaInicio;
	private final LocalDate fechaFin;

	public Momento(Integer idMomento, PeriodoAcademico periodo, Short numero, LocalDate fechaInicio, LocalDate fechaFin) {

		validarParametros(periodo, numero, fechaInicio, fechaFin);
		if (numero < 1 || numero > 3) {
			throw new IllegalArgumentException("Un período tiene hasta 3 momentos (1, 2 o 3)");
		}
		if (!fechaFin.isAfter(fechaInicio)) {
			throw new IllegalArgumentException("La fecha de fin debe ser posterior a la de inicio");
		}

		this.idMomento = idMomento;
		this.periodo = periodo;
		this.numero = numero;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}

	private void validarParametros(PeriodoAcademico periodo, Short numero, LocalDate fechaInicio, LocalDate fechaFin) {
		if (periodo == null) {
			throw new IllegalArgumentException("El campo periodo es obligatorio");
		}
		if (numero == null) {
			throw new IllegalArgumentException("El campo numero es obligatorio");
		}
		if (fechaInicio == null) {
			throw new IllegalArgumentException("El campo fecha inicio es obligatorio");
		}
		if (fechaFin == null) {
			throw new IllegalArgumentException("El campo fecha fin es obligatorio");
		}
	}

	public Integer getIdMomento() {
		return idMomento;
	}

	public PeriodoAcademico getPeriodo() {
		return periodo;
	}

	public Short getNumero() {
		return numero;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	@Override
	public String toString() {
		return "Momento [idMomento=" + idMomento + ", numero=" + numero + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + "]";
	}
}
