package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Momento;

public interface IMomentoRepositorio {

	Momento guardar(Momento momento);

	Optional<Momento> buscarPorId(int id);

	List<Momento> listarTodos();

	void eliminar(int id);
}
