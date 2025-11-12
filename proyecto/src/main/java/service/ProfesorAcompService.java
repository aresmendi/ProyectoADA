package service;

import java.util.List;
import java.util.Optional;

import dao.ExcursionDao;
import dao.ProfesorAcompDao;
import dao.ProfesorDao;
import exceptions.ReglaNegocioException;
import model.ProfesorAcomp;

public class ProfesorAcompService {
	private final ProfesorAcompDao padao = new ProfesorAcompDao();
	private final ProfesorDao pdao = new ProfesorDao();
	private final ExcursionDao edao = new ExcursionDao();

	public Integer asignarProfesor(Integer idProfesor, Integer idExcursion) {
		validarCamposComunes(idProfesor, idExcursion);

		ProfesorAcomp pa = pdao.encontrarPorId(idProfesor)
				.map((p) -> new ProfesorAcomp(p.getId(), p.getNombre(), p.getApellidos(), p.getNacimiento(),
						p.getTelf(), idExcursion))
				.orElseThrow(() -> new ReglaNegocioException("Error al obtener los datos del profesor"));
		return padao.crear(pa);

	}

	public List<ProfesorAcomp> listar() {
		return padao.encontrarTodos();
	}

	public Optional<ProfesorAcomp> obtenerPorId(Integer id) {
		return padao.encontrarPorId(id);
	}

	public List<ProfesorAcomp> obtenerProfesoresPorIdExcursion(Integer idExcur) {
		if (idExcur == null)
			throw new ReglaNegocioException("ID de excursión requerido");
		return padao.encontrarPorExcursion(idExcur);
	}

	public List<Integer> obtenerExcursionesPorIdProfesor(Integer id) {
		if (id == null)
			throw new ReglaNegocioException("ID de profesor requerido");
		return padao.encontrarExcursionesPorProfesor(id);
	}

	public boolean actualizarAsignacion(Integer idProf, Integer idExcur) {
		validarCamposComunes(idProf, idExcur);
		// Verificar que existe la relación
		ProfesorAcomp pa = padao.encontrarPorId(idProf)
				.orElseThrow(() -> new ReglaNegocioException("Asignación no encontrada"));
		// Verificar que existe la nueva excursión
		if (!edao.encontrarPorId(idExcur).isPresent()) {
			throw new ReglaNegocioException("La excursión no existe");
		}
		pa.setIdExcur(idExcur);
		return padao.actualizar(pa);
	}

	public boolean desasignar(Integer idProf, Integer idExcur) {
		validarCamposComunes(idProf, idExcur);

		List<ProfesorAcomp> asignaciones = padao.encontrarPorExcursion(idExcur);
		Optional<ProfesorAcomp> asignacion = asignaciones.stream().filter((pa) -> pa.getId().equals(idProf))
				.findFirst();

		if (!asignacion.isPresent()) {
			throw new ReglaNegocioException("El profesor no está asignado a esta excursión");
		}
		return padao.borrar(asignacion.get().getId());
	}

	public boolean borrar(Integer id) {
		if (id == null)
			throw new ReglaNegocioException("Id válido requerido");
		return padao.borrar(id);
	}

	// Métodos auxiliares
	private void validarCamposComunes(Integer idProfesor, Integer idExcursion) {
		if (idProfesor == null || !pdao.encontrarPorId(idProfesor).isPresent()) {
			throw new ReglaNegocioException("El profesor no existe");
		}
		if (idExcursion == null || !edao.encontrarPorId(idExcursion).isPresent()) {
			throw new ReglaNegocioException("La excursión no existe");
		}
	}
}
