package com.sudamericano.seguimiento_titulacion.dominio.entidades;

public class Paralelo {

	private final Integer idParalelo;
	private final Carrera carrera;
	private final PeriodoAcademico periodo;
	private final Short nivel;
	private final String nombre;
	private final String jornada;
	private final Usuario tutor;
	private final Matricula representante;

	public Paralelo(Integer idParalelo, Carrera carrera, PeriodoAcademico periodo, Short nivel, String nombre, String jornada, Usuario tutor, Matricula representante) {

		validarParametros(carrera, periodo, nivel, nombre, jornada, tutor);
		if (nivel < 1 || nivel > 6) {
			throw new IllegalArgumentException("El nivel debe estar entre 1 y 6");
		}

		this.idParalelo = idParalelo;
		this.carrera = carrera;
		this.periodo = periodo;
		this.nivel = nivel;
		this.nombre = nombre;
		this.jornada = jornada;
		this.tutor = tutor;
		this.representante = representante;
	}

	private void validarParametros(Carrera carrera, PeriodoAcademico periodo, Short nivel, String nombre, String jornada, Usuario tutor) {
		if (carrera == null) {
			throw new IllegalArgumentException("El campo carrera es obligatorio");
		}
		if (periodo == null) {
			throw new IllegalArgumentException("El campo periodo es obligatorio");
		}
		if (nivel == null) {
			throw new IllegalArgumentException("El campo nivel es obligatorio");
		}
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
		if (jornada == null || jornada.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo jornada es obligatorio");
		}
		if (tutor == null) {
			throw new IllegalArgumentException("El campo tutor es obligatorio");
		}
	}

	public Integer getIdParalelo() {
		return idParalelo;
	}

	public Carrera getCarrera() {
		return carrera;
	}

	public PeriodoAcademico getPeriodo() {
		return periodo;
	}

	public Short getNivel() {
		return nivel;
	}

	public String getNombre() {
		return nombre;
	}

	public String getJornada() {
		return jornada;
	}

	public Usuario getTutor() {
		return tutor;
	}

	public Matricula getRepresentante() {
		return representante;
	}

	@Override
	public String toString() {
		return "Paralelo [idParalelo=" + idParalelo + ", nivel=" + nivel + ", nombre=" + nombre + ", jornada=" + jornada + "]";
	}
}
