package com.sudamericano.seguimiento_titulacion.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RegistroAcademico {

	private final Integer idRegistro;
	private final Matricula matricula;
	private final Momento momento;
	private final BigDecimal porcentajeAsistencia;
	private final BigDecimal promedio;
	private final LocalDateTime fechaRegistro;

	public RegistroAcademico(Integer idRegistro, Matricula matricula, Momento momento, BigDecimal porcentajeAsistencia, BigDecimal promedio, LocalDateTime fechaRegistro) {

		validarParametros(matricula, momento, porcentajeAsistencia, promedio);
		if (porcentajeAsistencia.compareTo(BigDecimal.ZERO) < 0 || porcentajeAsistencia.compareTo(new BigDecimal("100")) > 0) {
			throw new IllegalArgumentException("El porcentaje de asistencia debe estar entre 0 y 100");
		}
		if (promedio.compareTo(BigDecimal.ZERO) < 0 || promedio.compareTo(BigDecimal.TEN) > 0) {
			throw new IllegalArgumentException("El promedio debe estar entre 0 y 10");
		}

		this.idRegistro = idRegistro;
		this.matricula = matricula;
		this.momento = momento;
		this.porcentajeAsistencia = porcentajeAsistencia;
		this.promedio = promedio;
		this.fechaRegistro = fechaRegistro;
	}

	private void validarParametros(Matricula matricula, Momento momento, BigDecimal porcentajeAsistencia, BigDecimal promedio) {
		if (matricula == null) {
			throw new IllegalArgumentException("El campo matricula es obligatorio");
		}
		if (momento == null) {
			throw new IllegalArgumentException("El campo momento es obligatorio");
		}
		if (porcentajeAsistencia == null) {
			throw new IllegalArgumentException("El campo porcentaje asistencia es obligatorio");
		}
		if (promedio == null) {
			throw new IllegalArgumentException("El campo promedio es obligatorio");
		}
	}

	public Integer getIdRegistro() {
		return idRegistro;
	}

	public Matricula getMatricula() {
		return matricula;
	}

	public Momento getMomento() {
		return momento;
	}

	public BigDecimal getPorcentajeAsistencia() {
		return porcentajeAsistencia;
	}

	public BigDecimal getPromedio() {
		return promedio;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}

	@Override
	public String toString() {
		return "RegistroAcademico [idRegistro=" + idRegistro + ", porcentajeAsistencia=" + porcentajeAsistencia + ", promedio=" + promedio + ", fechaRegistro=" + fechaRegistro + "]";
	}
}
