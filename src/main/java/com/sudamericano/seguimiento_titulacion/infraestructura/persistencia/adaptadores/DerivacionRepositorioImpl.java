package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Derivacion;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IDerivacionRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.DerivacionJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IDerivacionJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IDerivacionJpaRepositorio;

public class DerivacionRepositorioImpl implements IDerivacionRepositorio {

	private final IDerivacionJpaRepositorio jpaRepository;

	private final IDerivacionJpaMapper entityMapper;

	public DerivacionRepositorioImpl(IDerivacionJpaRepositorio jpaRepository, IDerivacionJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Derivacion guardar(Derivacion derivacion) {
		DerivacionJpa entity = entityMapper.toEntity(derivacion);
		DerivacionJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Derivacion> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Derivacion> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
