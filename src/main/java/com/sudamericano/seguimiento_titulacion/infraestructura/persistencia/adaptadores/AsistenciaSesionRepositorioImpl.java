package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.AsistenciaSesion;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IAsistenciaSesionRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.AsistenciaSesionId;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.AsistenciaSesionJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IAsistenciaSesionJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IAsistenciaSesionJpaRepositorio;

public class AsistenciaSesionRepositorioImpl implements IAsistenciaSesionRepositorio {

	private final IAsistenciaSesionJpaRepositorio jpaRepository;

	private final IAsistenciaSesionJpaMapper entityMapper;

	public AsistenciaSesionRepositorioImpl(IAsistenciaSesionJpaRepositorio jpaRepository, IAsistenciaSesionJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public AsistenciaSesion guardar(AsistenciaSesion asistenciaSesion) {
		AsistenciaSesionJpa entity = entityMapper.toEntity(asistenciaSesion);
		AsistenciaSesionJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<AsistenciaSesion> buscarPorId(int idSesion, int idMatricula) {
		return jpaRepository.findById(new AsistenciaSesionId(idSesion, idMatricula)).map(entityMapper::toDomain);
	}

	@Override
	public List<AsistenciaSesion> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int idSesion, int idMatricula) {
		jpaRepository.deleteById(new AsistenciaSesionId(idSesion, idMatricula));
	}
}
