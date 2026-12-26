package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Departamento;

public interface IDepartamentoRepositorio {

	Departamento guardar(Departamento departamento);

	Optional<Departamento> buscarPorId(int id);

	List<Departamento> listarTodos();

	void eliminar(int id);
}
