package com.sudamericano.seguimiento_titulacion.dominio.entidades;

public class Estudiante {

	private final Integer idEstudiante;
	private final Usuario usuario;
	private final Carrera carrera;
	private final String cedula;
	private final String nombres;
	private final String apellidos;
	private final String correo;
	private final String telefono;
	private final Boolean activo;

	public Estudiante(Integer idEstudiante, Usuario usuario, Carrera carrera, String cedula, String nombres, String apellidos, String correo, String telefono, Boolean activo) {

		validarParametros(carrera, cedula, nombres, apellidos, correo);
		if (!cedula.matches("^[0-9]{10}$")) {
			throw new IllegalArgumentException("La cédula debe tener 10 dígitos");
		}
		if (!correo.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
			throw new IllegalArgumentException("Correo inválido");
		}

		this.idEstudiante = idEstudiante;
		this.usuario = usuario;
		this.carrera = carrera;
		this.cedula = cedula;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.correo = correo;
		this.telefono = telefono;
		this.activo = activo != null ? activo : true;
	}

	private void validarParametros(Carrera carrera, String cedula, String nombres, String apellidos, String correo) {
		if (carrera == null) {
			throw new IllegalArgumentException("El campo carrera es obligatorio");
		}
		if (cedula == null || cedula.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo cedula es obligatorio");
		}
		if (nombres == null || nombres.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo nombres es obligatorio");
		}
		if (apellidos == null || apellidos.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo apellidos es obligatorio");
		}
		if (correo == null || correo.trim().isEmpty()) {
			throw new IllegalArgumentException("El campo correo es obligatorio");
		}
	}

	public Integer getIdEstudiante() {
		return idEstudiante;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public Carrera getCarrera() {
		return carrera;
	}

	public String getCedula() {
		return cedula;
	}

	public String getNombres() {
		return nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public String getCorreo() {
		return correo;
	}

	public String getTelefono() {
		return telefono;
	}

	public Boolean getActivo() {
		return activo;
	}

	@Override
	public String toString() {
		return "Estudiante [idEstudiante=" + idEstudiante + ", cedula=" + cedula + ", nombres=" + nombres + ", apellidos=" + apellidos + ", correo=" + correo + ", telefono=" + telefono + ", activo=" + activo + "]";
	}
}
