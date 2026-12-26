package com.sudamericano.seguimiento_titulacion.dominio.entidades;

public class Departamento {

	private final Integer idDepartamento;
	private final String nombre;
	private final String correo;

	public Departamento(Integer idDepartamento, String nombre, String correo) {

		validarParametros(nombre);

		this.idDepartamento = idDepartamento;
		this.nombre = nombre;
		this.correo = correo;
	}

	private void validarParametros(String nombre) {
		if (nombre == null || nombre.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombre es obligatorio");
		}
	}

	public Integer getIdDepartamento() {
		return idDepartamento;
	}

	public String getNombre() {
		return nombre;
	}

	public String getCorreo() {
		return correo;
	}

	@Override
	public String toString() {
		return "Departamento [idDepartamento=" + idDepartamento + ", nombre=" + nombre + ", correo=" + correo + "]";
	}
}
