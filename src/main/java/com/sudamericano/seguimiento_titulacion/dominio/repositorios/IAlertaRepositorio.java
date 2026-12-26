package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.Alerta;

public interface IAlertaRepositorio {

	Alerta guardar(Alerta alerta);

	Optional<Alerta> buscarPorId(int id);

	List<Alerta> listarTodos();

	void eliminar(int id);
}
