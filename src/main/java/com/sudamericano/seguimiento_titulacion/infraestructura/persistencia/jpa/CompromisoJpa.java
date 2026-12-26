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
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "compromiso",
		indexes = @Index(name = "ix_compromiso_estado", columnList = "estado, fecha_limite"),
		check = {
				@CheckConstraint(name = "ck_compromiso_responsable",
						constraint = "responsable IN ('ESTUDIANTE','GRUPO','TUTOR')"),
				@CheckConstraint(name = "ck_compromiso_estado",
						constraint = "estado IN ('PENDIENTE','CUMPLIDO','INCUMPLIDO')") })
public class CompromisoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_compromiso")
	private Integer idCompromiso;

	@ManyToOne
	@JoinColumn(name = "id_sesion", nullable = false)
	private SesionTutoriaJpa sesion;

	@ManyToOne
	@JoinColumn(name = "id_matricula")
	private MatriculaJpa matricula;

	@Column(name = "responsable", length = 12, nullable = false)
	private String responsable;

	@Column(name = "descripcion", length = 300, nullable = false)
	private String descripcion;

	@Column(name = "fecha_limite", nullable = false)
	private LocalDate fechaLimite;

	@ColumnDefault("'PENDIENTE'")
	@Column(name = "estado", length = 12, nullable = false)
	private String estado = "PENDIENTE";
}
