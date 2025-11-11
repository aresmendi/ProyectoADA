package app;

import controller.ExcursionController;
import controller.GrupoController;
import controller.MasterController;
import controller.ProfesorAcompController;
import controller.ProfesorController;
import service.ExcursionService;
import service.GrupoService;
import service.ProfesorAcompService;
import service.ProfesorService;
import view.ConsolaView;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		var view = new ConsolaView();
		var grupoService = new GrupoService();
		var grupoController = new GrupoController(view, grupoService);
		var profesorService = new ProfesorService();
		var profesorController = new ProfesorController(view, profesorService);
		var excursionService = new ExcursionService();
		var excursionController = new ExcursionController(view, excursionService, profesorService, grupoService);
		var profesorAcomService = new ProfesorAcompService();
		var profesorAcomController = new ProfesorAcompController(view, profesorAcomService, profesorService,
				excursionService);
		var controller = new MasterController(view, profesorController, grupoController, excursionController,
				profesorAcomController);
		controller.run();

	}

}
