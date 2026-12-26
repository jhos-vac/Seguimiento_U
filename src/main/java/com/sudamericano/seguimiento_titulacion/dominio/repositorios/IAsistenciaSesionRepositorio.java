package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.AsistenciaSesion;

public interface IAsistenciaSesionRepositorio {

	AsistenciaSesion guardar(AsistenciaSesion asistenciaSesion);

	Optional<AsistenciaSesion> buscarPorId(int idSesion, int idMatricula);

	List<AsistenciaSesion> listarTodos();

	void eliminar(int idSesion, int idMatricula);
}
