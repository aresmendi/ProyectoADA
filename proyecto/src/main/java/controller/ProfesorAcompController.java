package controller;

import service.ExcursionService;
import service.ProfesorAcompService;
import service.ProfesorService;
import view.ConsolaView;

public class ProfesorAcompController {
	private final ConsolaView view;
	private final ProfesorAcompService service;
	private final ProfesorService prservice;
	private final ExcursionService exservice;

	public ProfesorAcompController(ConsolaView view, ProfesorAcompService service, ProfesorService prservice,
			ExcursionService exservice) {
		super();
		this.view = view;
		this.service = service;
		this.prservice = prservice;
		this.exservice = exservice;
	}

	void asignar() {
		view.mostrarListaProfesores(prservice.listar());
		int idPr = view.pedirEntero("ID del profesor a asignar(Los puede ver en la lista superior)");
		view.mostrarListaExcursiones(exservice.listar());
		int idEx = view.pedirEntero("ID de la excursión a asignar(Los puede ver en la lista superior)");
		Integer id = service.asignarProfesor(idPr, idEx);
		view.info("Profesor asignado con id " + id);
	}

	void listar() {
		view.mostrarListaProfesoresAcomp(service.listar());
	}

	void actualizarAsignacion() {
		view.mostrarListaProfesores(prservice.listar());
		int idPr = view.pedirEntero("Nuevo ID del profesor a asignar(Los puede ver en la lista superior)");
		view.mostrarListaExcursiones(exservice.listar());
		int idEx = view.pedirEntero("Nuevo ID de la excursión a asignar(Los puede ver en la lista superior)");
		boolean ok = service.actualizarAsignacion(idPr, idEx);
		view.info(ok ? "Profesor asignado correctamente" : "No se encontró ningún profesor o excursión con ese ID");
	}

	void desasignar() {
		view.mostrarListaProfesoresAcomp(service.listar());
		int idPr = view.pedirEntero("ID del profesor a desasignar(Los puede ver en la lista superior)");
		view.mostrarListaExcursiones(exservice.listar());
		int idEx = view.pedirEntero("ID de la excursión a desasignar(Los puede ver en la lista superior)");
		boolean ok = service.desasignar(idPr, idEx);
		view.info(ok ? "Profesor deasignado correctamente" : "No se encontró ningún profesor o excursión con ese ID");
	}

	void borrar() {
		view.mostrarListaProfesoresAcomp(service.listar());
		int id = view.pedirEntero("ID del profesor acompañante a borrar");
		boolean ok = service.borrar(id);
		view.info(ok ? "Profesor eliminado correctamente" : "No se encontró ningún profesor con ese ID");
	}

	void verPorId() {
		view.mostrarListaProfesoresAcomp(service.listar());
		int id = view.pedirEntero("ID del profesor a consultar(Los puede ver en la lista superior");
		service.obtenerPorId(id).ifPresentOrElse((prof) -> view.info("*" + prof),
				() -> view.info("Atención! No se encontró ningún profesor con ese ID"));
	}

	void verProfesoresAcompPorIdExcursion() {
		view.mostrarListaExcursiones(exservice.listar());
		int id = view.pedirEntero("ID de la excursión a consultar(Los puede ver en la lista superior)");
		service.obtenerProfesoresPorIdExcursion(id).forEach((prof) -> view.info("*" + prof));
	}

	void verExcursionesPorIdProfesorAcomp() {
		view.mostrarListaProfesoresAcomp(service.listar());
		int id = view.pedirEntero("ID del profesor a consultar(Los puede ver en la lista superior");
		service.obtenerExcursionesPorIdProfesor(id).forEach((ex) -> view.info("*" + ex));
	}
}
