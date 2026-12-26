package com.sudamericano.seguimiento_titulacion.dominio.entidades;

import java.time.LocalDateTime;

public class Alerta {

	private final Integer idAlerta;
	private final Matricula matricula;
	private final Momento momento;
	private final String motivo;
	private final String nivel;
	private final String origen;
	private final String descripcion;
	private final String estado;
	private final LocalDateTime fecha;

	public Alerta(Integer idAlerta, Matricula matricula, Momento momento, String motivo, String nivel, String origen, String descripcion, String estado, LocalDateTime fecha) {

		validarParametros(matricula, momento, motivo, nivel, descripcion);

		this.idAlerta = idAlerta;
		this.matricula = matricula;
		this.momento = momento;
		this.motivo = motivo;
		this.nivel = nivel;
		this.origen = origen != null ? origen : "MANUAL";
		this.descripcion = descripcion;
		this.estado = estado != null ? estado : "ABIERTA";
		this.fecha = fecha;
	}

	private void validarParametros(Matricula matricula, Momento momento, String motivo, String nivel, String descripcion) {
		if (matricula == null) {
			throw new IllegalArgumentException("El campo matricula es obligatorio");
		}
		if (momento == null) {
			throw new IllegalArgumentException("El campo momento es obligatorio");
		}
		if (motivo == null || motivo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo motivo es obligatorio");
		}
		if (nivel == null || nivel.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nivel es obligatorio");
		}
		if (descripcion == null || descripcion.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo descripcion es obligatorio");
		}
	}

	public Integer getIdAlerta() {
		return idAlerta;
	}

	public Matricula getMatricula() {
		return matricula;
	}

	public Momento getMomento() {
		return momento;
	}

	public String getMotivo() {
		return motivo;
	}

	public String getNivel() {
		return nivel;
	}

	public String getOrigen() {
		return origen;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public String getEstado() {
		return estado;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	@Override
	public String toString() {
		return "Alerta [idAlerta=" + idAlerta + ", motivo=" + motivo + ", nivel=" + nivel + ", origen=" + origen + ", descripcion=" + descripcion + ", estado=" + estado + ", fecha=" + fecha + "]";
	}
}
