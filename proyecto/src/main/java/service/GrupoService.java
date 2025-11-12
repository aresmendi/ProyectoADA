package service;

import java.util.List;
import java.util.Optional;

import dao.GrupoDao;
import exceptions.ReglaNegocioException;
import model.Grupo;

public class GrupoService {
	private final GrupoDao dao = new GrupoDao();

	// Crear nuevo grupo
	public Integer crearGrupo(String nombre, String etapa, int numAlu) {
		validarCamposComunes(nombre, etapa, numAlu);
		return dao.crear(new Grupo(nombre, etapa, numAlu));
	}

	// Listar todos los grupos
	public List<Grupo> listar() {
		return dao.encontrarTodos();
	}

	// Buscar grupo por id
	public Optional<Grupo> obtenerPorId(Integer id) {
		return dao.encontrarPorId(id);
	}

	// Actualizar grupo existente
	public boolean actualizar(Integer id, String nombre, String etapa, int numAlu) {
		if (id == null)
			throw new ReglaNegocioException("Id válido requerido");
		validarCamposComunes(nombre, etapa, numAlu);
		return dao.actualizar(new Grupo(nombre, etapa, numAlu));
	}

	// Borrar grupo
	public boolean borrar(Integer id) {
		if (id == null)
			throw new ReglaNegocioException("Id válido requerido");
		return dao.borrar(id);
	}

	/** Validaciones generales */
	private void validarCamposComunes(String nombre, String etapa, int numAlu) {
		if (nombre == null || nombre.isBlank())
			throw new ReglaNegocioException("El nombre es obligatorio");
		if (etapa == null || (!etapa.equalsIgnoreCase("ESO") && !etapa.equalsIgnoreCase("Bachiller")
				&& !etapa.equalsIgnoreCase("FP")))
			throw new ReglaNegocioException("Etapa solo puede ser ESO, Bachiller o FP");
		if (numAlu <= 0)
			throw new ReglaNegocioException("No puede haber un grupo sin alumnos");
	}
}
