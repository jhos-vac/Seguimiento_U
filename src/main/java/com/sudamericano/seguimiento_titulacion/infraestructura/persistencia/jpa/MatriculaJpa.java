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
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "matricula",
		indexes = @Index(name = "ix_matricula_paralelo", columnList = "id_paralelo"),
		uniqueConstraints = @UniqueConstraint(name = "uq_matricula", columnNames = { "id_estudiante", "id_paralelo" }),
		check = @CheckConstraint(name = "ck_matricula_estado",
						constraint = "estado IN ('ACTIVA','RETIRADA')"))
public class MatriculaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_matricula")
	private Integer idMatricula;

	@ManyToOne
	@JoinColumn(name = "id_estudiante", nullable = false)
	private EstudianteJpa estudiante;

	@ManyToOne
	@JoinColumn(name = "id_paralelo", nullable = false)
	private ParaleloJpa paralelo;

	@ColumnDefault("'ACTIVA'")
	@Column(name = "estado", length = 10, nullable = false)
	private String estado = "ACTIVA";

	@ColumnDefault("CURRENT_DATE")
	@Column(name = "fecha", nullable = false)
	private LocalDate fecha = LocalDate.now();
}
