package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Estudiante;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IEstudianteRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.EstudianteJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IEstudianteJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IEstudianteJpaRepositorio;

public class EstudianteRepositorioImpl implements IEstudianteRepositorio {

	private final IEstudianteJpaRepositorio jpaRepository;

	private final IEstudianteJpaMapper entityMapper;

	public EstudianteRepositorioImpl(IEstudianteJpaRepositorio jpaRepository, IEstudianteJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Estudiante guardar(Estudiante estudiante) {
		EstudianteJpa entity = entityMapper.toEntity(estudiante);
		EstudianteJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Estudiante> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Estudiante> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
