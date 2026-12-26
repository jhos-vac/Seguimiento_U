package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Alerta;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IAlertaRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.AlertaJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IAlertaJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IAlertaJpaRepositorio;

public class AlertaRepositorioImpl implements IAlertaRepositorio {

	private final IAlertaJpaRepositorio jpaRepository;

	private final IAlertaJpaMapper entityMapper;

	public AlertaRepositorioImpl(IAlertaJpaRepositorio jpaRepository, IAlertaJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Alerta guardar(Alerta alerta) {
		AlertaJpa entity = entityMapper.toEntity(alerta);
		AlertaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Alerta> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Alerta> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
