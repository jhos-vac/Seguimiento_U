package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;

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
@Table(name = "momento",
		uniqueConstraints = @UniqueConstraint(name = "uq_momento", columnNames = { "id_periodo", "numero" }),
		check = {
				@CheckConstraint(name = "ck_momento_numero",
						constraint = "numero BETWEEN 1 AND 3"),
				@CheckConstraint(name = "ck_momento_fechas",
						constraint = "fecha_fin > fecha_inicio") })
public class MomentoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_momento")
	private Integer idMomento;

	@ManyToOne
	@JoinColumn(name = "id_periodo", nullable = false)
	private PeriodoAcademicoJpa periodo;

	@Column(name = "numero", nullable = false)
	private Short numero;

	@Column(name = "fecha_inicio", nullable = false)
	private LocalDate fechaInicio;

	@Column(name = "fecha_fin", nullable = false)
	private LocalDate fechaFin;
}
