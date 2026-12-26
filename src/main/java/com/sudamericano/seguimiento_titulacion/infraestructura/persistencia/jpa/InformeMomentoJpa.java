package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;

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
@Table(name = "informe_momento",
		uniqueConstraints = @UniqueConstraint(name = "uq_informe", columnNames = { "id_paralelo", "id_momento" }),
		check = @CheckConstraint(name = "ck_informe_estado",
						constraint = "estado IN ('BORRADOR','ENVIADO','OBSERVADO','APROBADO')"))
public class InformeMomentoJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_informe")
	private Integer idInforme;

	@ManyToOne
	@JoinColumn(name = "id_paralelo", nullable = false)
	private ParaleloJpa paralelo;

	@ManyToOne
	@JoinColumn(name = "id_momento", nullable = false)
	private MomentoJpa momento;

	@Column(name = "resumen", columnDefinition = "TEXT", nullable = false)
	private String resumen;

	@Column(name = "conclusiones", columnDefinition = "TEXT")
	private String conclusiones;

	@Column(name = "recomendaciones", columnDefinition = "TEXT")
	private String recomendaciones;

	@ColumnDefault("'BORRADOR'")
	@Column(name = "estado", length = 10, nullable = false)
	private String estado = "BORRADOR";

	@Column(name = "fecha_envio")
	private LocalDateTime fechaEnvio;

	@ManyToOne
	@JoinColumn(name = "id_revisor")
	private UsuarioJpa revisor;

	@Column(name = "observacion", length = 300)
	private String observacion;

	@Column(name = "fecha_revision")
	private LocalDateTime fechaRevision;
}
