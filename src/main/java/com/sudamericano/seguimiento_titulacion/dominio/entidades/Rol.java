package com.sudamericano.seguimiento_titulacion.dominio.entidades;

public class Rol {

	private final Integer idRol;
	private final String nombre;
	private final String descripcion;

	public Rol(Integer idRol, String nombre, String descripcion) {

		validarParametros(nombre);

		this.idRol = idRol;
		this.nombre = nombre;
		this.descripcion = descripcion;
	}

	private void validarParametros(String nombre) {
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
	}

	public Integer getIdRol() {
		return idRol;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	@Override
	public String toString() {
		return "Rol [idRol=" + idRol + ", nombre=" + nombre + ", descripcion=" + descripcion + "]";
	}
}
