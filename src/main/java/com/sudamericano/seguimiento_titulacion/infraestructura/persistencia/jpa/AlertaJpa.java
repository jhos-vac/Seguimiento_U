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
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "alerta",
		indexes = {
				@Index(name = "ix_alerta_estado", columnList = "estado"),
				@Index(name = "ix_alerta_matricula", columnList = "id_matricula") },
		check = {
				@CheckConstraint(name = "ck_alerta_motivo",
						constraint = "motivo IN ('ASISTENCIA','RENDIMIENTO','PERSONAL','ECONOMICO','OTRO')"),
				@CheckConstraint(name = "ck_alerta_nivel",
						constraint = "nivel IN ('BAJO','MEDIO','ALTO')"),
				@CheckConstraint(name = "ck_alerta_origen",
						constraint = "origen IN ('AUTOMATICA','MANUAL')"),
				@CheckConstraint(name = "ck_alerta_estado",
						constraint = "estado IN ('ABIERTA','EN_SEGUIMIENTO','CERRADA')") })
public class AlertaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_alerta")
	private Integer idAlerta;

	@ManyToOne
	@JoinColumn(name = "id_matricula", nullable = false)
	private MatriculaJpa matricula;

	@ManyToOne
	@JoinColumn(name = "id_momento", nullable = false)
	private MomentoJpa momento;

	@Column(name = "motivo", length = 15, nullable = false)
	private String motivo;

	@Column(name = "nivel", length = 5, nullable = false)
	private String nivel;

	@ColumnDefault("'MANUAL'")
	@Column(name = "origen", length = 10, nullable = false)
	private String origen = "MANUAL";

	@Column(name = "descripcion", length = 300, nullable = false)
	private String descripcion;

	@ColumnDefault("'ABIERTA'")
	@Column(name = "estado", length = 15, nullable = false)
	private String estado = "ABIERTA";

	@CreationTimestamp
	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "fecha", nullable = false, updatable = false)
	private LocalDateTime fecha;
}
