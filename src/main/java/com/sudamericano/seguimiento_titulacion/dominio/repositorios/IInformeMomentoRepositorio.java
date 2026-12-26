package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.InformeMomento;

public interface IInformeMomentoRepositorio {

	InformeMomento guardar(InformeMomento informeMomento);

	Optional<InformeMomento> buscarPorId(int id);

	List<InformeMomento> listarTodos();

	void eliminar(int id);
}
