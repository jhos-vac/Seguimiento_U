package com.sudamericano.seguimiento_titulacion.dominio.entidades;

import java.time.LocalDateTime;

public class Derivacion {

	private final Integer idDerivacion;
	private final Alerta alerta;
	private final Departamento departamento;
	private final String motivo;
	private final String estado;
	private final String respuesta;
	private final LocalDateTime fechaEnvio;
	private final LocalDateTime fechaRespuesta;

	public Derivacion(Integer idDerivacion, Alerta alerta, Departamento departamento, String motivo, String estado, String respuesta, LocalDateTime fechaEnvio, LocalDateTime fechaRespuesta) {

		validarParametros(alerta, departamento, motivo);

		this.idDerivacion = idDerivacion;
		this.alerta = alerta;
		this.departamento = departamento;
		this.motivo = motivo;
		this.estado = estado != null ? estado : "ENVIADA";
		this.respuesta = respuesta;
		this.fechaEnvio = fechaEnvio;
		this.fechaRespuesta = fechaRespuesta;
	}

	private void validarParametros(Alerta alerta, Departamento departamento, String motivo) {
		if (alerta == null) {
			throw new IllegalArgumentException("El campo alerta es obligatorio");
		}
		if (departamento == null) {
			throw new IllegalArgumentException("El campo departamento es obligatorio");
		}
		if (motivo == null || motivo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo motivo es obligatorio");
		}
	}

	public Integer getIdDerivacion() {
		return idDerivacion;
	}

	public Alerta getAlerta() {
		return alerta;
	}

	public Departamento getDepartamento() {
		return departamento;
	}

	public String getMotivo() {
		return motivo;
	}

	public String getEstado() {
		return estado;
	}

	public String getRespuesta() {
		return respuesta;
	}

	public LocalDateTime getFechaEnvio() {
		return fechaEnvio;
	}

	public LocalDateTime getFechaRespuesta() {
		return fechaRespuesta;
	}

	@Override
	public String toString() {
		return "Derivacion [idDerivacion=" + idDerivacion + ", motivo=" + motivo + ", estado=" + estado + ", respuesta=" + respuesta + ", fechaEnvio=" + fechaEnvio + ", fechaRespuesta=" + fechaRespuesta + "]";
	}
}
