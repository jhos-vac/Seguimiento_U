package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Paralelo;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IParaleloRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.ParaleloJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IParaleloJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IParaleloJpaRepositorio;

public class ParaleloRepositorioImpl implements IParaleloRepositorio {

	private final IParaleloJpaRepositorio jpaRepository;

	private final IParaleloJpaMapper entityMapper;

	public ParaleloRepositorioImpl(IParaleloJpaRepositorio jpaRepository, IParaleloJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Paralelo guardar(Paralelo paralelo) {
		ParaleloJpa entity = entityMapper.toEntity(paralelo);
		ParaleloJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Paralelo> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Paralelo> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
