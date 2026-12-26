package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Momento;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IMomentoRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.MomentoJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IMomentoJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IMomentoJpaRepositorio;

public class MomentoRepositorioImpl implements IMomentoRepositorio {

	private final IMomentoJpaRepositorio jpaRepository;

	private final IMomentoJpaMapper entityMapper;

	public MomentoRepositorioImpl(IMomentoJpaRepositorio jpaRepository, IMomentoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Momento guardar(Momento momento) {
		MomentoJpa entity = entityMapper.toEntity(momento);
		MomentoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Momento> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Momento> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
