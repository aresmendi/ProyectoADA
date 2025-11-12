package service;



import java.util.List;

import org.bson.Document;

import dao.ExcursionDao;
import dao.ResenyaDao;
import exceptions.ReglaNegocioException;
import model.Resenya;

public class ResenyaService {
	private final ResenyaDao dao = new ResenyaDao();
	private final ExcursionDao edao = new ExcursionDao();
	
	public Document crearResenya(Integer excuId, String comentario, int puntuacion) {
		validarCamposComunes(excuId, comentario, puntuacion);
		edao.finalizar(excuId);
		return dao.crear(new Resenya(excuId, comentario, puntuacion));
	}
	
	public List<Resenya> buscarPorRangoPuntuacion(int min, int max){
		validarFiltros(min, max);
		return dao.buscarPorRangoPuntuacion(min, max);
	}
	
	/** Métodos auxiliares */
	private void validarCamposComunes(Integer excuId, String comentario, int puntuacion) {
		if(excuId == null || !edao.encontrarPorId(excuId).isPresent())
			throw new ReglaNegocioException("El Id de la excursion no existe");
		if(comentario == null || comentario.isBlank()) 
			throw new ReglaNegocioException("El comentario es obligatorio");
		if(puntuacion <0 || puntuacion >10) 
			throw new ReglaNegocioException("La puntuación ha de estar entre 1 y 10");
	}
	private void validarFiltros(int min, int max) {
		if(min > max )
			throw new ReglaNegocioException("El mínimo no puede ser mayor que el máximo");
		if( min<0 || max>10)
			throw new ReglaNegocioException("El mínimo no puede ser menos de 0 ni el máximo mayor de 10");

	}
}
