package com.sudamericano.seguimiento_titulacion.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.sudamericano.seguimiento_titulacion.dominio.entidades.PeriodoAcademico;

public interface IPeriodoAcademicoRepositorio {

	PeriodoAcademico guardar(PeriodoAcademico periodoAcademico);

	Optional<PeriodoAcademico> buscarPorId(int id);

	List<PeriodoAcademico> listarTodos();

	void eliminar(int id);
}
