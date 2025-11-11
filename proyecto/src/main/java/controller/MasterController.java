package controller;

import exceptions.ReglaNegocioException;
import view.ConsolaView;

public class MasterController {
	private final ConsolaView view;
	private final ProfesorController profController;
	private final GrupoController grupController;
	private final ExcursionController excuController;
	private final ProfesorAcompController profAcomController;

	public MasterController(ConsolaView view, ProfesorController profController, GrupoController grupController,
			ExcursionController excuController, ProfesorAcompController profAcomController) {
		super();
		this.view = view;
		this.profController = profController;
		this.grupController = grupController;
		this.excuController = excuController;
		this.profAcomController = profAcomController;
	}

	public void run() {
		int op;
		do {
			op = view.menu();
			try {
				switch (op) {
				case 1 -> profController.crear();
				case 2 -> grupController.crear();
				case 3 -> grupController.borrar();
				case 4 -> excuController.crear();
				case 5 -> excuController.borrar();
				case 6 -> excuController.actualizar();
				case 7 -> excuController.listar(); // Revisar
				// case 8 -> excuController.listarEntreDosFechas();
				// case 9 -> hacerResenya();
				// case 10 -> listarResenyasPorRangoDePuntuacion();
				case 11 -> view.info("¡Hasta la próxima!");
				default -> view.error("Introduzca un número válido");
				}
			} catch (ReglaNegocioException e) {
				view.error("Atención! " + e.getMessage());
			} catch (RuntimeException e) {
				view.error("Error inesperado " + e.getMessage());
			}
		} while (op != 11);
	}

}
