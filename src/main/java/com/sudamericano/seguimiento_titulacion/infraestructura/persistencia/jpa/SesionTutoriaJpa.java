package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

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
@Table(name = "sesion_tutoria",
		indexes = @Index(name = "ix_sesion_paralelo", columnList = "id_paralelo, id_momento"),
		check = {
				@CheckConstraint(name = "ck_sesion_tipo",
						constraint = "tipo IN ('GRUPAL','INDIVIDUAL')"),
				@CheckConstraint(name = "ck_sesion_modalidad",
						constraint = "modalidad IN ('PRESENCIAL','VIRTUAL')"),
				@CheckConstraint(name = "ck_sesion_estado",
						constraint = "estado IN ('PROGRAMADA','REALIZADA','CANCELADA')"),
				@CheckConstraint(name = "ck_sesion_horas",
						constraint = "hora_fin > hora_inicio"),
				@CheckConstraint(name = "ck_sesion_individual",
						constraint = "(tipo = 'INDIVIDUAL') = (id_matricula IS NOT NULL)"),
				@CheckConstraint(name = "ck_sesion_alerta",
						constraint = "id_alerta IS NULL OR tipo = 'INDIVIDUAL'"),
				@CheckConstraint(name = "ck_sesion_realizada",
						constraint = "estado <> 'REALIZADA' OR desarrollo IS NOT NULL") })
public class SesionTutoriaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_sesion")
	private Integer idSesion;

	@ManyToOne
	@JoinColumn(name = "id_paralelo", nullable = false)
	private ParaleloJpa paralelo;

	@ManyToOne
	@JoinColumn(name = "id_momento", nullable = false)
	private MomentoJpa momento;

	@ManyToOne
	@JoinColumn(name = "id_tutor", nullable = false)
	private UsuarioJpa tutor;

	@Column(name = "tipo", length = 10, nullable = false)
	private String tipo;

	@ManyToOne
	@JoinColumn(name = "id_matricula")
	private MatriculaJpa matricula;

	@ManyToOne
	@JoinColumn(name = "id_alerta")
	private AlertaJpa alerta;

	@ColumnDefault("'PRESENCIAL'")
	@Column(name = "modalidad", length = 10, nullable = false)
	private String modalidad = "PRESENCIAL";

	@Column(name = "fecha", nullable = false)
	private LocalDate fecha;

	@Column(name = "hora_inicio", nullable = false)
	private LocalTime horaInicio;

	@Column(name = "hora_fin", nullable = false)
	private LocalTime horaFin;

	@Column(name = "tema", length = 200, nullable = false)
	private String tema;

	@Column(name = "desarrollo", columnDefinition = "TEXT")
	private String desarrollo;

	@ColumnDefault("'PROGRAMADA'")
	@Column(name = "estado", length = 10, nullable = false)
	private String estado = "PROGRAMADA";
}
