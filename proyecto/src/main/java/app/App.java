package app;

import controller.ExcursionController;
import controller.GrupoController;
import controller.MasterController;
import controller.ProfesorController;
import controller.ResenyaController;
import service.ExcursionService;
import service.GrupoService;
import service.ProfesorService;
import service.ResenyaService;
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
		var resenyaService = new ResenyaService();
		var resenyaController = new ResenyaController(view, resenyaService, excursionService);
		var controller = new MasterController(view, profesorController, grupoController, excursionController,
				resenyaController);
		controller.run();

	}

}
