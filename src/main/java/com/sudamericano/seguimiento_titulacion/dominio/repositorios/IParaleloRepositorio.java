package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Paralelo;

public interface IParaleloRepositorio {

	Paralelo guardar(Paralelo paralelo);

	Optional<Paralelo> buscarPorId(int id);

	List<Paralelo> listarTodos();

	void eliminar(int id);
}
