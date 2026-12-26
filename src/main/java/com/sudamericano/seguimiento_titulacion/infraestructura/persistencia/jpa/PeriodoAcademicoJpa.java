package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "periodo_academico",
		check = @CheckConstraint(name = "ck_periodo_fechas",
						constraint = "fecha_fin > fecha_inicio"))
public class PeriodoAcademicoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_periodo")
	private Integer idPeriodo;

	@Column(name = "nombre", length = 40, nullable = false, unique = true)
	private String nombre;

	@Column(name = "fecha_inicio", nullable = false)
	private LocalDate fechaInicio;

	@Column(name = "fecha_fin", nullable = false)
	private LocalDate fechaFin;

	@ColumnDefault("false")
	@Column(name = "activo", nullable = false)
	private Boolean activo = false;
}
