package com.sudamericano.seguimiento_titulacion.dominio.entidades;

public class AsistenciaSesion {

	private final SesionTutoria sesion;
	private final Matricula matricula;
	private final Boolean asistio;
	private final String observacion;

	public AsistenciaSesion(SesionTutoria sesion, Matricula matricula, Boolean asistio, String observacion) {

		validarParametros(sesion, matricula, asistio);

		this.sesion = sesion;
		this.matricula = matricula;
		this.asistio = asistio;
		this.observacion = observacion;
	}

	private void validarParametros(SesionTutoria sesion, Matricula matricula, Boolean asistio) {
		if (sesion == null) {
			throw new IllegalArgumentException("El campo sesion es obligatorio");
		}
		if (matricula == null) {
			throw new IllegalArgumentException("El campo matricula es obligatorio");
		}
		if (asistio == null) {
			throw new IllegalArgumentException("El campo asistio es obligatorio");
		}
	}

	public SesionTutoria getSesion() {
		return sesion;
	}

	public Matricula getMatricula() {
		return matricula;
	}

	public Boolean getAsistio() {
		return asistio;
	}

	public String getObservacion() {
		return observacion;
	}

	@Override
	public String toString() {
		return "AsistenciaSesion [asistio=" + asistio + ", observacion=" + observacion + "]";
	}
}
