package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Usuario;

public interface IUsuarioRepositorio {

	Usuario guardar(Usuario usuario);

	Optional<Usuario> buscarPorId(int id);

	List<Usuario> listarTodos();

	void eliminar(int id);
}
