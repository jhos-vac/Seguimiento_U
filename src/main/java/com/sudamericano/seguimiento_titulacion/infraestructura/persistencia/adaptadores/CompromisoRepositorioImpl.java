package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Compromiso;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.ICompromisoRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.CompromisoJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.ICompromisoJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.ICompromisoJpaRepositorio;

public class CompromisoRepositorioImpl implements ICompromisoRepositorio {

	private final ICompromisoJpaRepositorio jpaRepository;

	private final ICompromisoJpaMapper entityMapper;

	public CompromisoRepositorioImpl(ICompromisoJpaRepositorio jpaRepository, ICompromisoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Compromiso guardar(Compromiso compromiso) {
		CompromisoJpa entity = entityMapper.toEntity(compromiso);
		CompromisoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Compromiso> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Compromiso> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
