package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;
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
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "derivacion",
		check = {
				@CheckConstraint(name = "ck_derivacion_estado",
						constraint = "estado IN ('ENVIADA','ATENDIDA','CERRADA')"),
				@CheckConstraint(name = "ck_derivacion_respuesta",
						constraint = "estado = 'ENVIADA' OR respuesta IS NOT NULL") })
public class DerivacionJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_derivacion")
	private Integer idDerivacion;

	@ManyToOne
	@JoinColumn(name = "id_alerta", nullable = false)
	private AlertaJpa alerta;

	@ManyToOne
	@JoinColumn(name = "id_departamento", nullable = false)
	private DepartamentoJpa departamento;

	@Column(name = "motivo", length = 300, nullable = false)
	private String motivo;

	@ColumnDefault("'ENVIADA'")
	@Column(name = "estado", length = 10, nullable = false)
	private String estado = "ENVIADA";

	@Column(name = "respuesta", length = 300)
	private String respuesta;

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha_envio", nullable = false, updatable = false)
	private LocalDateTime fechaEnvio;

	@Column(name = "fecha_respuesta")
	private LocalDateTime fechaRespuesta;
}
