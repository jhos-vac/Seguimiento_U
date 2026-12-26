package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Matricula;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IMatriculaRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.MatriculaJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IMatriculaJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IMatriculaJpaRepositorio;

public class MatriculaRepositorioImpl implements IMatriculaRepositorio {

	private final IMatriculaJpaRepositorio jpaRepository;

	private final IMatriculaJpaMapper entityMapper;

	public MatriculaRepositorioImpl(IMatriculaJpaRepositorio jpaRepository, IMatriculaJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Matricula guardar(Matricula matricula) {
		MatriculaJpa entity = entityMapper.toEntity(matricula);
		MatriculaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Matricula> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Matricula> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
