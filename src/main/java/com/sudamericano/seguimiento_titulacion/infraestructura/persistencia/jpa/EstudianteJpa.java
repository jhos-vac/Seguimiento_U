package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "estudiante",
		check = @CheckConstraint(name = "ck_estudiante_cedula",
						constraint = "cedula ~ '^[0-9]{10}$'"))
public class EstudianteJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_estudiante")
	private Integer idEstudiante;

	@OneToOne
	@JoinColumn(name = "id_usuario", unique = true)
	private UsuarioJpa usuario;

	@ManyToOne
	@JoinColumn(name = "id_carrera", nullable = false)
	private CarreraJpa carrera;

	@Column(name = "cedula", length = 10, nullable = false, unique = true)
	private String cedula;

	@Column(name = "nombres", length = 80, nullable = false)
	private String nombres;

	@Column(name = "apellidos", length = 80, nullable = false)
	private String apellidos;

	@Column(name = "correo", length = 120, nullable = false, unique = true)
	private String correo;

	@Column(name = "telefono", length = 15)
	private String telefono;

	@ColumnDefault("true")
	@Column(name = "activo", nullable = false)
	private Boolean activo = true;
}
