package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.RegistroAcademico;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IRegistroAcademicoRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.RegistroAcademicoJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IRegistroAcademicoJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IRegistroAcademicoJpaRepositorio;

public class RegistroAcademicoRepositorioImpl implements IRegistroAcademicoRepositorio {

	private final IRegistroAcademicoJpaRepositorio jpaRepository;

	private final IRegistroAcademicoJpaMapper entityMapper;

	public RegistroAcademicoRepositorioImpl(IRegistroAcademicoJpaRepositorio jpaRepository, IRegistroAcademicoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public RegistroAcademico guardar(RegistroAcademico registroAcademico) {
		RegistroAcademicoJpa entity = entityMapper.toEntity(registroAcademico);
		RegistroAcademicoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<RegistroAcademico> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<RegistroAcademico> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
