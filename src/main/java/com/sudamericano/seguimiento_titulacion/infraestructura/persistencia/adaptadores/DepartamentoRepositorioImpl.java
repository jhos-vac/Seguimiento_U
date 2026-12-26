package com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Departamento;
import com.sudamericano.seguimiento_titulacion.dominio.repositorios.IDepartamentoRepositorio;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.jpa.DepartamentoJpa;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.mapeadores.IDepartamentoJpaMapper;
import com.sudamericano.seguimiento_titulacion.infraestructura.persistencia.repositorios.IDepartamentoJpaRepositorio;

public class DepartamentoRepositorioImpl implements IDepartamentoRepositorio {

	private final IDepartamentoJpaRepositorio jpaRepository;

	private final IDepartamentoJpaMapper entityMapper;

	public DepartamentoRepositorioImpl(IDepartamentoJpaRepositorio jpaRepository, IDepartamentoJpaMapper entityMapper) {
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Departamento guardar(Departamento departamento) {
		DepartamentoJpa entity = entityMapper.toEntity(departamento);
		DepartamentoJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Departamento> buscarPorId(int id) {
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<Departamento> listarTodos() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
