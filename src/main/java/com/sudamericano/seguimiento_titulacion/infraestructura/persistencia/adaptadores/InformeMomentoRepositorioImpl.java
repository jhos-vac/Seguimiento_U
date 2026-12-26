package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.InformeMomento;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IInformeMomentoRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.InformeMomentoJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IInformeMomentoJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IInformeMomentoJpaRepositorio;

public class InformeMomentoRepositorioImpl implements IInformeMomentoRepositorio {

	private final IInformeMomentoJpaRepositorio jpaRepository;

	private final IInformeMomentoJpaMapper entityMapper;

	public InformeMomentoRepositorioImpl(IInformeMomentoJpaRepositorio jpaRepository, IInformeMomentoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public InformeMomento guardar(InformeMomento informeMomento) {
		InformeMomentoJpa entity = entityMapper.toEntity(informeMomento);
		InformeMomentoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<InformeMomento> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<InformeMomento> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
