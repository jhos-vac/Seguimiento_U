package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.PeriodoAcademico;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IPeriodoAcademicoRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.PeriodoAcademicoJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IPeriodoAcademicoJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IPeriodoAcademicoJpaRepositorio;

public class PeriodoAcademicoRepositorioImpl implements IPeriodoAcademicoRepositorio {

	private final IPeriodoAcademicoJpaRepositorio jpaRepository;

	private final IPeriodoAcademicoJpaMapper entityMapper;

	public PeriodoAcademicoRepositorioImpl(IPeriodoAcademicoJpaRepositorio jpaRepository, IPeriodoAcademicoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public PeriodoAcademico guardar(PeriodoAcademico periodoAcademico) {
		PeriodoAcademicoJpa entity = entityMapper.toEntity(periodoAcademico);
		PeriodoAcademicoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<PeriodoAcademico> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<PeriodoAcademico> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
