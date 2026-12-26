package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "registro_academico",
		uniqueConstraints = @UniqueConstraint(name = "uq_registro", columnNames = { "id_matricula", "id_momento" }),
		check = {
				@CheckConstraint(name = "ck_registro_asistencia",
						constraint = "porcentaje_asistencia BETWEEN 0 AND 100"),
				@CheckConstraint(name = "ck_registro_promedio",
						constraint = "promedio BETWEEN 0 AND 10") })
public class RegistroAcademicoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_registro")
	private Integer idRegistro;

	@ManyToOne
	@JoinColumn(name = "id_matricula", nullable = false)
	private MatriculaJpa matricula;

	@ManyToOne
	@JoinColumn(name = "id_momento", nullable = false)
	private MomentoJpa momento;

	@Column(name = "porcentaje_asistencia", precision = 5, scale = 2, nullable = false)
	private BigDecimal porcentajeAsistencia;

	@Column(name = "promedio", precision = 4, scale = 2, nullable = false)
	private BigDecimal promedio;

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha_registro", nullable = false, updatable = false)
	private LocalDateTime fechaRegistro;
}
