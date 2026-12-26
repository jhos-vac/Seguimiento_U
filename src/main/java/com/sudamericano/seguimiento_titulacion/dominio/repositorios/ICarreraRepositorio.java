package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Carrera;

public interface ICarreraRepositorio {

	Carrera guardar(Carrera carrera);

	Optional<Carrera> buscarPorId(int id);

	List<Carrera> listarTodos();

	void eliminar(int id);
}
