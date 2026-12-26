package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;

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
@Table(name = "paralelo",
		uniqueConstraints = @UniqueConstraint(name = "uq_paralelo",
				columnNames = { "id_carrera", "id_periodo", "nivel", "nombre", "jornada" }),
		check = {
				@CheckConstraint(name = "ck_paralelo_nivel",
						constraint = "nivel BETWEEN 1 AND 6"),
				@CheckConstraint(name = "ck_paralelo_jornada",
						constraint = "jornada IN ('MATUTINA','VESPERTINA','NOCTURNA')") })
public class ParaleloJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_paralelo")
	private Integer idParalelo;

	@ManyToOne
	@JoinColumn(name = "id_carrera", nullable = false)
	private CarreraJpa carrera;

	@ManyToOne
	@JoinColumn(name = "id_periodo", nullable = false)
	private PeriodoAcademicoJpa periodo;

	@Column(name = "nivel", nullable = false)
	private Short nivel;

	@Column(name = "nombre", length = 5, nullable = false)
	private String nombre;

	@Column(name = "jornada", length = 12, nullable = false)
	private String jornada;

	@ManyToOne
	@JoinColumn(name = "id_tutor", nullable = false)
	private UsuarioJpa tutor;

	@ManyToOne
	@JoinColumn(name = "id_representante")
	private MatriculaJpa representante;
}
