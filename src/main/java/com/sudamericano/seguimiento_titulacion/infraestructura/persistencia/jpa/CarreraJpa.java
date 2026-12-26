package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "carrera")
public class CarreraJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_carrera")
	private Integer idCarrera;

	@Column(name = "codigo", length = 10, nullable = false, unique = true)
	private String codigo;

	@Column(name = "nombre", length = 120, nullable = false)
	private String nombre;

	@ManyToOne
	@JoinColumn(name = "id_coordinador", nullable = false)
	private UsuarioJpa coordinador;

	@ColumnDefault("true")
	@Column(name = "activo", nullable = false)
	private Boolean activo = true;
}
