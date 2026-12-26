package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Matricula;

public interface IMatriculaRepositorio {

	Matricula guardar(Matricula matricula);

	Optional<Matricula> buscarPorId(int id);

	List<Matricula> listarTodos();

	void eliminar(int id);
}
