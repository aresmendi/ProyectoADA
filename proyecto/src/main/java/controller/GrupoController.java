package controller;

import service.GrupoService;
import view.ConsolaView;

public class GrupoController {
	private final ConsolaView view;
	private final GrupoService service;

	public GrupoController(ConsolaView view, GrupoService service) {
		super();
		this.view = view;
		this.service = service;
	}

	void crear() {
		String nombre = view.pedir("Nombre");
		String etapa = view.pedir("Etapa");
		int numAlu = view.pedirEntero("Número de alumnos");

		Integer id = service.crearGrupo(nombre, etapa, numAlu);
		view.info("Grupo creado con id " + id);
	}

	void listar() {
		view.mostrarListaGrupos(service.listar());
	}

	void actualizar() {
		view.mostrarListaGrupos(service.listar());
		int id = view.pedirEntero("ID del grupo a actualizar (Los puede ver en la lista superior)");
		String nombre = view.pedir("Nuevo nombre");
		String etapa = view.pedir("Nueva etapa");
		int numAlu = view.pedirEntero("Nuevo nñumero de alumnos");

		boolean ok = service.actualizar(id, nombre, etapa, numAlu);
		view.info(ok ? "Grupo actualizado correctamente" : "No se encontró ningún grupo con ese ID");
	}

	void borrar() {
		view.mostrarListaGrupos(service.listar());
		int id = view.pedirEntero("ID del grupo a eliminar (Los puede ver en la lista superior)");
		boolean ok = service.borrar(id);
		view.info(ok ? "Grupo eliminado correctamente" : "No se encontró ningún grupo con ese ID");
	}

	void verPorId() {
		view.mostrarListaGrupos(service.listar());
		int id = view.pedirEntero("ID del grupo a consultar(Los puede ver en la lista superior)");
		service.obtenerPorId(id).ifPresentOrElse((grupo) -> view.info("*" + grupo),
				() -> view.info("Atención! No se encontró ningún grupo con ese ID"));
	}

}
