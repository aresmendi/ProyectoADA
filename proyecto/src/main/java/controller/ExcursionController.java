package controller;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import service.ExcursionService;
import service.GrupoService;
import service.ProfesorService;
import view.ConsolaView;

public class ExcursionController {
	private final ConsolaView view;
	private final ExcursionService service;
	private final ProfesorService prservice;
	private final GrupoService grservice;

	public ExcursionController(ConsolaView view, ExcursionService service, ProfesorService prservice,
			GrupoService grservice) {
		super();
		this.view = view;
		this.service = service;
		this.prservice = prservice;
		this.grservice = grservice;

	}

	void crear() {
		String destino = view.pedir("Destino");
		int duracion = view.pedirEntero("Duración");
		Date fecha = view.pedirFecha("Fecha");
		int importe = view.pedirEntero("Importe");
		view.mostrarListaProfesores(prservice.listar());
		List<Integer> idsProfesores = new ArrayList<>(); // Para evitar el null pointer exception!!
		while (true) {
			view.info("Introduzca IDs de profesores que acompañarán. Para acabar introduzca 0");
			int id = view
					.pedirEntero("Introduzca IDs de profesores que acompañarán(Los puede ver en la lista superior)");
			if (id == 0) {
				view.info("Continuando con la creación de la excursión");
				break;
			}
			idsProfesores.add(id);
			view.info("Profesor con id " + id + " añadido correctamente");
		}
		view.mostrarListaGrupos(grservice.listar());
		int idgr = view
				.pedirEntero("Introduzca ID del grupo que va a la excursión (Los puede ver en la lista superior)");
		String estado = null;
		Integer id = service.crearExcursion(destino, duracion, fecha, importe, idsProfesores, idgr, estado);
		view.info("Excursión creada con id" + id);
	}

	void listar() {
		view.mostrarListaExcursiones(service.listar());
	}

	void verPorId() {
		view.mostrarListaExcursiones(service.listar());
		int id = view.pedirEntero("ID de la excursión a consultar(Los puede ver en la lista superior)");
		service.obtenerPorId(id).ifPresentOrElse((ex) -> view.info("*" + ex),
				() -> view.info("Atención! No se encontró ninguna excursión con ese ID"));
	}

	void actualizar() {
		view.mostrarListaExcursiones(service.listar());
		int idex = view.pedirEntero("ID de la excursión a actualizar(Los puede ver en la lista superior)");
		String destino = view.pedir("Destino");
		int duracion = view.pedirEntero("Duración");
		Date fecha = view.pedirFecha("Fecha");
		int importe = view.pedirEntero("Importe");
		view.mostrarListaProfesores(prservice.listar());
		List<Integer> idsProfesores = new ArrayList<>(); // Para evitar el null pointer exception!!
		while (true) {
			view.info("Introduzca IDs de profesores que acompañarán. Para acabar introduzca 0");
			int id = view
					.pedirEntero("Introduzca IDs de profesores que acompañarán(Los puede ver en la lista superior)");
			if (id == 0) {
				view.info("Continuando con la creación de la excursión");
				break;
			}
			idsProfesores.add(id);
			view.info("Profesor con id " + id + " añadido correctamente");
		}
		view.mostrarListaGrupos(grservice.listar());
		int idgr = view
				.pedirEntero("Introduzca ID del grupo que va a la excursión (Los puede ver en la lista superior)");
		String estado = view.pedir("Estado");
		boolean ok = service.actualizar(idex, destino, duracion, fecha, importe, idsProfesores, idgr, estado);
		view.info(ok ? "Excursión actualizada correctamente" : "No se encontró ninguna excursión con ese ID");
	}

	void borrar() {
		view.mostrarListaExcursiones(service.listar());
		int id = view.pedirEntero("ID de la excursión a borrar(Los puede ver en la lista superior)");
		boolean ok = service.borrar(id);
		view.info(ok ? "Excursión borrada correctamente" : "No se encontró ninguna excursión con ese ID");
	}
	
	void listarPorRangoFecha() {
		Date inicio = view.pedirFecha("Introduzca fecha de inicio del rango");
		Date fin = view.pedirFecha("Introzca fecha de final del rango");
		view.mostrarListaExcursiones(service.listarPorRangoFecha(inicio, fin));
	}
}
