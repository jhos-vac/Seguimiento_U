package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Compromiso;

public interface ICompromisoRepositorio {

	Compromiso guardar(Compromiso compromiso);

	Optional<Compromiso> buscarPorId(int id);

	List<Compromiso> listarTodos();

	void eliminar(int id);
}
