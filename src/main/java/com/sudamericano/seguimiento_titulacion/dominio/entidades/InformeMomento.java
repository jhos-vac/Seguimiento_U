package com.sudamericano.seguimiento_titulacion.dominio.entidades;

import java.time.LocalDateTime;

public class InformeMomento {

	private final Integer idInforme;
	private final Paralelo paralelo;
	private final Momento momento;
	private final String resumen;
	private final String conclusiones;
	private final String recomendaciones;
	private final String estado;
	private final LocalDateTime fechaEnvio;
	private final Usuario revisor;
	private final String observacion;
	private final LocalDateTime fechaRevision;

	public InformeMomento(Integer idInforme, Paralelo paralelo, Momento momento, String resumen, String conclusiones, String recomendaciones, String estado, LocalDateTime fechaEnvio, Usuario revisor, String observacion, LocalDateTime fechaRevision) {

		validarParametros(paralelo, momento, resumen);

		this.idInforme = idInforme;
		this.paralelo = paralelo;
		this.momento = momento;
		this.resumen = resumen;
		this.conclusiones = conclusiones;
		this.recomendaciones = recomendaciones;
		this.estado = estado != null ? estado : "BORRADOR";
		this.fechaEnvio = fechaEnvio;
		this.revisor = revisor;
		this.observacion = observacion;
		this.fechaRevision = fechaRevision;
	}

	private void validarParametros(Paralelo paralelo, Momento momento, String resumen) {
		if (paralelo == null) {
			throw new IllegalArgumentException("El campo paralelo es obligatorio");
		}
		if (momento == null) {
			throw new IllegalArgumentException("El campo momento es obligatorio");
		}
		if (resumen == null || resumen.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo resumen es obligatorio");
		}
	}

	public Integer getIdInforme() {
		return idInforme;
	}

	public Paralelo getParalelo() {
		return paralelo;
	}

	public Momento getMomento() {
		return momento;
	}

	public String getResumen() {
		return resumen;
	}

	public String getConclusiones() {
		return conclusiones;
	}

	public String getRecomendaciones() {
		return recomendaciones;
	}

	public String getEstado() {
		return estado;
	}

	public LocalDateTime getFechaEnvio() {
		return fechaEnvio;
	}

	public Usuario getRevisor() {
		return revisor;
	}

	public String getObservacion() {
		return observacion;
	}

	public LocalDateTime getFechaRevision() {
		return fechaRevision;
	}

	@Override
	public String toString() {
		return "InformeMomento [idInforme=" + idInforme + ", resumen=" + resumen + ", conclusiones=" + conclusiones + ", recomendaciones=" + recomendaciones + ", estado=" + estado + ", fechaEnvio=" + fechaEnvio + ", observacion=" + observacion + ", fechaRevision=" + fechaRevision + "]";
	}
}
