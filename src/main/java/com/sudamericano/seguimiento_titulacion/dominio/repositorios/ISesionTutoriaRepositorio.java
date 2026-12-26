package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.SesionTutoria;

public interface ISesionTutoriaRepositorio {

	SesionTutoria guardar(SesionTutoria sesionTutoria);

	Optional<SesionTutoria> buscarPorId(int id);

	List<SesionTutoria> listarTodos();

	void eliminar(int id);
}
