package com.sudamericano.seguimiento_titulacion.dominio.entidades;

public class Carrera {

	private final Integer idCarrera;
	private final String codigo;
	private final String nombre;
	private final Usuario coordinador;
	private final Boolean activo;

	public Carrera(Integer idCarrera, String codigo, String nombre, Usuario coordinador, Boolean activo) {

		validarParametros(codigo, nombre, coordinador);

		this.idCarrera = idCarrera;
		this.codigo = codigo;
		this.nombre = nombre;
		this.coordinador = coordinador;
		this.activo = activo != null ? activo : true;
	}

	private void validarParametros(String codigo, String nombre, Usuario coordinador) {
		if (codigo == null || codigo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo codigo es obligatorio");
		}
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
		if (coordinador == null) {
			throw new IllegalArgumentException("El campo coordinador es obligatorio");
		}
	}

	public Integer getIdCarrera() {
		return idCarrera;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public Usuario getCoordinador() {
		return coordinador;
	}

	public Boolean getActivo() {
		return activo;
	}

	@Override
	public String toString() {
		return "Carrera [idCarrera=" + idCarrera + ", codigo=" + codigo + ", nombre=" + nombre + ", activo=" + activo + "]";
	}
}
