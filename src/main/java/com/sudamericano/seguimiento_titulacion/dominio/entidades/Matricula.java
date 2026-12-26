package com.sudamericano.seguimiento_titulacion.dominio.entidades;

import java.time.LocalDate;

public class Matricula {

	private final Integer idMatricula;
	private final Estudiante estudiante;
	private final Paralelo paralelo;
	private final String estado;
	private final LocalDate fecha;

	public Matricula(Integer idMatricula, Estudiante estudiante, Paralelo paralelo, String estado, LocalDate fecha) {

		validarParametros(estudiante, paralelo);

		this.idMatricula = idMatricula;
		this.estudiante = estudiante;
		this.paralelo = paralelo;
		this.estado = estado != null ? estado : "ACTIVA";
		this.fecha = fecha != null ? fecha : LocalDate.now();
	}

	private void validarParametros(Estudiante estudiante, Paralelo paralelo) {
		if (estudiante == null) {
			throw new IllegalArgumentException("El campo estudiante es obligatorio");
		}
		if (paralelo == null) {
			throw new IllegalArgumentException("El campo paralelo es obligatorio");
		}
	}

	public Integer getIdMatricula() {
		return idMatricula;
	}

	public Estudiante getEstudiante() {
		return estudiante;
	}

	public Paralelo getParalelo() {
		return paralelo;
	}

	public String getEstado() {
		return estado;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	@Override
	public String toString() {
		return "Matricula [idMatricula=" + idMatricula + ", estado=" + estado + ", fecha=" + fecha + "]";
	}
}
