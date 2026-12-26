package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Estudiante;

public interface IEstudianteRepositorio {

	Estudiante guardar(Estudiante estudiante);

	Optional<Estudiante> buscarPorId(int id);

	List<Estudiante> listarTodos();

	void eliminar(int id);
}
