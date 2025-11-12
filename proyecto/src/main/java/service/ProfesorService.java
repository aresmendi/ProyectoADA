package service;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import dao.ProfesorDao;
import exceptions.ReglaNegocioException;
import model.Profesor;

public class ProfesorService {
	private ProfesorDao dao = new ProfesorDao();

	// Crear nuevo profesor
	public Integer crearProfesor(String nombre, String apellidos, Date nacimiento, int telf) {
		validarCamposComunes(nombre, apellidos, nacimiento, telf);
		return dao.crear(new Profesor(nombre, apellidos, nacimiento, telf));
	}

	// Listar todos los profesores
	public List<Profesor> listar() {
		return dao.encontrarTodos();
	}

	// Buscar profesor por id
	public Optional<Profesor> obtenerPorId(Integer id) {
		return dao.encontrarPorId(id);
	}

	// Actualizar profesor existente
	public boolean actualizar(Integer id, String nombre, String apellidos, Date nacimiento, int telf) {
		if (id == null)
			throw new ReglaNegocioException("Id válido requerido");
		validarCamposComunes(nombre, apellidos, nacimiento, telf);
		return dao.actualizar(new Profesor(id, nombre, apellidos, nacimiento, telf));
	}

	public boolean borrar(Integer id) {
		if (id == null)
			throw new ReglaNegocioException("Id válido requerido");
		return dao.borrar(id);
	}

	// Métodos auxiliares
	/** Validaciones generales */
	private void validarCamposComunes(String nombre, String apellidos, Date nacimiento, int telf) {
		if (nombre == null || nombre.isBlank())
			throw new ReglaNegocioException("El nombre es obligatorio");
		if (apellidos == null || apellidos.isBlank())
			throw new ReglaNegocioException("El nombre es obligatorio");
		if (nacimiento == null || nacimiento.toString().isBlank())
			throw new ReglaNegocioException("La fecha de nacimiento es obligatoria");
		if (telf < 0 || telf > 999999999)
			throw new ReglaNegocioException("El número de teléfono debe ser un entero positivo de no más de 9 dígitos");
	}
}
