package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Carrera;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.ICarreraRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.CarreraJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.ICarreraJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.ICarreraJpaRepositorio;

public class CarreraRepositorioImpl implements ICarreraRepositorio {

	private final ICarreraJpaRepositorio jpaRepository;

	private final ICarreraJpaMapper entityMapper;

	public CarreraRepositorioImpl(ICarreraJpaRepositorio jpaRepository, ICarreraJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Carrera guardar(Carrera carrera) {
		CarreraJpa entity = entityMapper.toEntity(carrera);
		CarreraJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Carrera> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Carrera> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
