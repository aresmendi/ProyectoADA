package controller;

import java.util.List;

import org.bson.Document;

import model.Resenya;
import service.ExcursionService;
import service.ResenyaService;
import view.ConsolaView;

public class ResenyaController {
	private final ConsolaView view;
	private final ResenyaService service;
	private final ExcursionService exervice;
	
	public ResenyaController(ConsolaView view, ResenyaService service, ExcursionService exervice) {
		super();
		this.view = view;
		this.service = service;
		this.exervice = exervice;
	}
	
	void resenyar() {
		view.mostrarListaExcursiones(exervice.listar());
		int idEx = view.pedirEntero("ID de la excursión a resenyar (Las puede ver en la lista superior)");
		String comentario = view.pedir("Comentarios de la excursión");
		int puntuacion = view.pedirEntero("Introduzca puntuación de la excursión (0-10)");
		Document resenya = service.crearResenya(idEx, comentario, puntuacion);
		view.info("Reseña publicada" + resenya);
	}
	
	void filtrarPorPuntuacion() {
		int min = view.pedirEntero("Introduzca el rango mínimo de puntuación");
		int max = view.pedirEntero("Introduzca el rango máximo de puntuación");
		List<Resenya> lista = service.buscarPorRangoPuntuacion(min, max);
		view.mostrarListaResenyas(lista);
	}
}
