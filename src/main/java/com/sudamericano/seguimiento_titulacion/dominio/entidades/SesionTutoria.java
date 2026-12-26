package com.sudamericano.seguimiento_titulacion.dominio.entidades;

import java.time.LocalDate;
import java.time.LocalTime;

public class SesionTutoria {

	private final Integer idSesion;
	private final Paralelo paralelo;
	private final Momento momento;
	private final Usuario tutor;
	private final String tipo;
	private final Matricula matricula;
	private final Alerta alerta;
	private final String modalidad;
	private final LocalDate fecha;
	private final LocalTime horaInicio;
	private final LocalTime horaFin;
	private final String tema;
	private final String desarrollo;
	private final String estado;

	public SesionTutoria(Integer idSesion, Paralelo paralelo, Momento momento, Usuario tutor, String tipo, Matricula matricula, Alerta alerta, String modalidad, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin, String tema, String desarrollo, String estado) {

		validarParametros(paralelo, momento, tutor, tipo, fecha, horaInicio, horaFin, tema);
		if (!horaFin.isAfter(horaInicio)) {
			throw new IllegalArgumentException("La hora de fin debe ser posterior a la de inicio");
		}
		if ("INDIVIDUAL".equals(tipo) != (matricula != null)) {
			throw new IllegalArgumentException("Una tutoría individual lleva un estudiante y una grupal no");
		}

		this.idSesion = idSesion;
		this.paralelo = paralelo;
		this.momento = momento;
		this.tutor = tutor;
		this.tipo = tipo;
		this.matricula = matricula;
		this.alerta = alerta;
		this.modalidad = modalidad != null ? modalidad : "PRESENCIAL";
		this.fecha = fecha;
		this.horaInicio = horaInicio;
		this.horaFin = horaFin;
		this.tema = tema;
		this.desarrollo = desarrollo;
		this.estado = estado != null ? estado : "PROGRAMADA";
	}

	private void validarParametros(Paralelo paralelo, Momento momento, Usuario tutor, String tipo, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin, String tema) {
		if (paralelo == null) {
			throw new IllegalArgumentException("El campo paralelo es obligatorio");
		}
		if (momento == null) {
			throw new IllegalArgumentException("El campo momento es obligatorio");
		}
		if (tutor == null) {
			throw new IllegalArgumentException("El campo tutor es obligatorio");
		}
		if (tipo == null || tipo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo tipo es obligatorio");
		}
		if (fecha == null) {
			throw new IllegalArgumentException("El campo fecha es obligatorio");
		}
		if (horaInicio == null) {
			throw new IllegalArgumentException("El campo hora inicio es obligatorio");
		}
		if (horaFin == null) {
			throw new IllegalArgumentException("El campo hora fin es obligatorio");
		}
		if (tema == null || tema.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo tema es obligatorio");
		}
	}

	public Integer getIdSesion() {
		return idSesion;
	}

	public Paralelo getParalelo() {
		return paralelo;
	}

	public Momento getMomento() {
		return momento;
	}

	public Usuario getTutor() {
		return tutor;
	}

	public String getTipo() {
		return tipo;
	}

	public Matricula getMatricula() {
		return matricula;
	}

	public Alerta getAlerta() {
		return alerta;
	}

	public String getModalidad() {
		return modalidad;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public LocalTime getHoraInicio() {
		return horaInicio;
	}

	public LocalTime getHoraFin() {
		return horaFin;
	}

	public String getTema() {
		return tema;
	}

	public String getDesarrollo() {
		return desarrollo;
	}

	public String getEstado() {
		return estado;
	}

	@Override
	public String toString() {
		return "SesionTutoria [idSesion=" + idSesion + ", tipo=" + tipo + ", modalidad=" + modalidad + ", fecha=" + fecha + ", horaInicio=" + horaInicio + ", horaFin=" + horaFin + ", tema=" + tema + ", desarrollo=" + desarrollo + ", estado=" + estado + "]";
	}
}
