package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Rol;

public interface IRolRepositorio {

	Rol guardar(Rol rol);

	Optional<Rol> buscarPorId(int id);

	List<Rol> listarTodos();

	void eliminar(int id);
}
