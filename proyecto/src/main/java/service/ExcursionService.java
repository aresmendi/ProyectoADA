package service;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import dao.ExcursionDao;
import dao.GrupoDao;
import dao.ProfesorDao;
import exceptions.ReglaNegocioException;
import model.Excursion;

public class ExcursionService {
	private final ExcursionDao edao = new ExcursionDao();
	private final ProfesorDao pdao = new ProfesorDao();
	private final GrupoDao gdao = new GrupoDao();

	public Integer crearExcursion(String destino, int duracion, Date fecha, int importe, List<Integer> idsProfesores,
			Integer idGrupo, String estado) {
		validarCamposComunes(destino, duracion, fecha, importe, idsProfesores, idGrupo);
		return edao.create(new Excursion(destino, duracion, fecha, importe, idsProfesores, idGrupo, estado));
	}

	public List<Excursion> listar() {
		return edao.findAll();
	}

	public Optional<Excursion> obtenerPorId(Integer id) {
		return edao.findById(id);
	}

	public boolean actualizar(Integer id, String destino, int duracion, Date fecha, int importe,
			List<Integer> idsProfesores, Integer idGrupo, String estado) {
		if (id == null)
			throw new ReglaNegocioException("Id de excursión válido requerido");
		validarCamposComunes(destino, duracion, fecha, importe, idsProfesores, idGrupo);
		return edao.update(new Excursion(id, destino, duracion, fecha, importe, idsProfesores, idGrupo, estado));
	}

	public boolean borrar(Integer id) {
		if (id == null)
			throw new ReglaNegocioException("Id válido requerido");
		return edao.delete(id);
	}
	
	public List<Excursion> listarPorRangoFecha(Date inicio, Date fin){
		if(inicio.after(fin))
			throw new ReglaNegocioException("El rango inicial no puede ser posterior al final");
		return edao.findByDateRange(inicio, fin);
	}

	// Métodos auxiliares
	private void validarCamposComunes(String destino, int duracion, Date fecha, int importe,
			List<Integer> idsProfesores, Integer idGrupo) {
		if (destino == null || destino.isBlank())
			throw new ReglaNegocioException("El destino es obligatorio");
		if (duracion <= 0)
			throw new ReglaNegocioException("La duración no puede ser 0 ni inferior");
		if (fecha == null || fecha.toString().isBlank())
			throw new ReglaNegocioException("La fecha es obligatoria");
		if (importe <= 0)
			throw new ReglaNegocioException("El importe no puede ser 0 ni inferior");
		for (Integer id : idsProfesores) {
			if (!pdao.findById(id).isPresent()) {
				throw new ReglaNegocioException("Los profesores deben existir");
			}
		}
		if (idGrupo == null || !gdao.findById(idGrupo).isPresent())
			throw new ReglaNegocioException("El id del grupo no existe");
	}
}
