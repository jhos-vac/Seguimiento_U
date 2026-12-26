package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.SesionTutoria;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.ISesionTutoriaRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.SesionTutoriaJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.ISesionTutoriaJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.ISesionTutoriaJpaRepositorio;

public class SesionTutoriaRepositorioImpl implements ISesionTutoriaRepositorio {

	private final ISesionTutoriaJpaRepositorio jpaRepository;

	private final ISesionTutoriaJpaMapper entityMapper;

	public SesionTutoriaRepositorioImpl(ISesionTutoriaJpaRepositorio jpaRepository, ISesionTutoriaJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public SesionTutoria guardar(SesionTutoria sesionTutoria) {
		SesionTutoriaJpa entity = entityMapper.toEntity(sesionTutoria);
		SesionTutoriaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<SesionTutoria> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<SesionTutoria> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
