package controller;

import java.sql.Date;

import service.ProfesorService;
import view.ConsolaView;

public class ProfesorController {
	private final ConsolaView view;
	private final ProfesorService service;

	public ProfesorController(ConsolaView view, ProfesorService service) {
		super();
		this.view = view;
		this.service = service;
	}

	void crear() {
		String nombre = view.pedir("Nombre");
		String apellidos = view.pedir("Apellidos");
		Date nacimiento = view.pedirFecha("Fecha de nacimiento");
		int telf = view.pedirEntero("Número de teléfono");
		Integer id = service.crearProfesor(nombre, apellidos, nacimiento, telf);
		view.info("Profesor creado con id " + id);
	}

	void listar() {
		view.mostrarListaProfesores(service.listar());
	}

	void actualizar() {
		view.mostrarListaProfesores(service.listar());
		int id = view.pedirEntero("ID del profesor a actualizar (Los puede ver en la lista superior)");
		String nombre = view.pedir("Nuevo nombre");
		String apellidos = view.pedir("Nuevos apellidos");
		Date nacimiento = view.pedirFecha("Nueva fecha de nacimiento");
		int telf = view.pedirEntero("Nuevo número de teléfono");
		boolean ok = service.actualizar(id, nombre, apellidos, nacimiento, telf);
		view.info(ok ? "Profesor actualizado correctamente" : "No se encontró ningún profesor con ese ID");
	}

	void borrar() {
		view.mostrarListaProfesores(service.listar());
		int id = view.pedirEntero("ID del profesor a eliminar (Los puede ver en la lista superior)");
		boolean ok = service.borrar(id);
		view.info(ok ? "Profesor eliminado correctamente" : "No se encontró ningún profesor con ese ID");
	}

	void verPorId() {
		view.mostrarListaProfesores(service.listar());
		int id = view.pedirEntero("ID del profesor a consultar(Los puede ver en la lista superior");
		service.obtenerPorId(id).ifPresentOrElse((prof) -> view.info("*" + prof),
				() -> view.info("Atención! No se encontró ningún profesor con ese ID"));
	}
}
