package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Derivacion;

public interface IDerivacionRepositorio {

	Derivacion guardar(Derivacion derivacion);

	Optional<Derivacion> buscarPorId(int id);

	List<Derivacion> listarTodos();

	void eliminar(int id);
}
