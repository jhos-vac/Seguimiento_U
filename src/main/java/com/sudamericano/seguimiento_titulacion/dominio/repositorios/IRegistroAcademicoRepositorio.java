package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.RegistroAcademico;

public interface IRegistroAcademicoRepositorio {

	RegistroAcademico guardar(RegistroAcademico registroAcademico);

	Optional<RegistroAcademico> buscarPorId(int id);

	List<RegistroAcademico> listarTodos();

	void eliminar(int id);
}
