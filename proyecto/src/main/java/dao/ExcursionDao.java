package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Excursion;

public class ExcursionDao implements Dao<Excursion, Integer> {

	@Override
	public Integer create(Excursion t) {
		// TODO Auto-generated method stub
		if (t == null)
			throw new IllegalArgumentException("Excursión no puede ser null");
		final String sql = "INSERT INTO excursiones (destino, duracion, fecha, importe, idGrupo,  estado) VALUES (?,?,?,?,?,?)";
		try (Connection con = Conexion.get();
				PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, t.getDestino());
			ps.setInt(2, t.getDuracion());
			ps.setDate(3, t.getFecha());
			ps.setInt(4, t.getImporte());
			ps.setInt(5, t.getIdGrupo());
			ps.setString(6, t.getEstado());
			int rows = ps.executeUpdate();
			if (rows != 1) {
				throw new RuntimeException("El INSERT no afectó exactamente a 1 fila (rows=" + rows + ")");
			}
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next()) {
					Integer idExcursion = keys.getInt(1);

					// Insertar profesores en la tabla intermedia
					if (t.getIdsProfesores() != null && !t.getIdsProfesores().isEmpty()) {
						insertarProfesores(con, idExcursion, t.getIdsProfesores());
					}

					return idExcursion;
				} else {
					throw new RuntimeException("No se devolvió la clave generada ¿Es id autoincremental?");
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			String msg = String.format("Error creando excusión | SQLState=%s | ErrorCode=%d | Message=%s",
					e.getSQLState(), e.getErrorCode(), e.getMessage());
			throw new RuntimeException(msg, e);
		}
	}

	@Override
	public Optional<Excursion> findById(Integer id) {
		// TODO Auto-generated method stub
		String sql = "SELECT e.id, e.destino, e.duracion, e.fecha, e.importe, e.idGrupo, g.nombre AS grupoNombre, e.estado"
				+ "FROM excursiones e " + "LEFT JOIN grupos g ON e.idGrupo = g.id " + "WHERE e.id = ?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Excursion excursion = map(rs);
					cargarProfesores(con, excursion);
					return Optional.of(excursion);
				}
			}
		} catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Error buscando excursión por ID", e);
		}
		return Optional.empty();
	}

	@Override
	public List<Excursion> findAll() {
		// TODO Auto-generated method stub
		String sql = "SELECT e.id, e.destino, e.duracion, e.fecha, e.importe, e.idGrupo, g.nombre AS grupoNombre, e.estado"
				+ "FROM excursiones e " + "LEFT JOIN grupos g ON e.idGrupo = g.id";
		List<Excursion> lista = new ArrayList<>();
		try (Connection con = Conexion.get();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Excursion excursion = map(rs);
				cargarProfesores(con, excursion);
				lista.add(excursion);
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error buscando todas las excursiones", e);
		}
		return lista;
	}

	@Override
	public boolean update(Excursion t) {
		// TODO Auto-generated method stub
		String sql = "UPDATE excursiones SET destino = ?, duracion = ?, fecha = ?, importe = ?, idGrupo = ?, estado = ? WHERE id = ?";

		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, t.getDestino());
			ps.setInt(2, t.getDuracion());
			ps.setDate(3, t.getFecha());
			ps.setInt(4, t.getImporte());
			ps.setInt(5, t.getIdGrupo());
			ps.setString(6, t.getEstado());
			ps.setInt(7, t.getId());

			int rows = ps.executeUpdate();

			// Actualizar profesores: eliminar antiguos e insertar nuevos
			if (rows == 1 && t.getIdsProfesores() != null) {
				eliminarProfesores(con, t.getId());
				insertarProfesores(con, t.getId(), t.getIdsProfesores());
			}

			return rows == 1;

		} catch (SQLException e) {
			throw new RuntimeException("Error actualizando excursión", e);
		}
	}

	@Override
	public boolean delete(Integer id) {
		// TODO Auto-generated method stub
		// Primero eliminamos la relación con los profesores
		try (Connection con = Conexion.get()) {
			eliminarProfesores(con, id);
			// Después la excursión
			String sql = "DELETE FROM excursiones WHERE id = ?";
			try (PreparedStatement ps = con.prepareStatement(sql)) {
				ps.setInt(1, id);
				int rows = ps.executeUpdate();
				return rows == 1;
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error eliminando excursión", e);
		}
	}
	
	public List<Excursion> findByDateRange(Date inicio, Date fin){
		List<Excursion> lista = new ArrayList<>();
		String sql = "SELECT * FROM excursiones WHERE fecha BETWEEN ? AND ?";
		try (Connection con = Conexion.get();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Excursion excursion = map(rs);
				cargarProfesores(con, excursion);
				lista.add(excursion);
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error buscando las excursiones en este rango", e);
		}
		return lista;
	}

	// ========== MÉTODOS AUXILIARES ==========

	private Excursion map(ResultSet rs) throws SQLException {
		return new Excursion(rs.getInt("id"), rs.getString("destino"), rs.getInt("duracion"), rs.getDate("fecha"),
				rs.getInt("importe"), new ArrayList<>(), // Se llenará después
				new ArrayList<>(), // Se llenará después
				rs.getInt("idGrupo"), rs.getString("grupoNombre"), rs.getString("estado"));
	}

	private void cargarProfesores(Connection con, Excursion excursion) throws SQLException {
		String sql = "SELECT p.id, p.nombre, p.apellidos " + "FROM profesoresAcomp pa "
				+ "JOIN profesores p ON pa.idProf = p.id " + "WHERE pa.idExcur = ?";

		List<Integer> ids = new ArrayList<>();
		List<String> nombres = new ArrayList<>();

		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, excursion.getId());

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					ids.add(rs.getInt("id"));
					nombres.add(rs.getString("nombre") + " " + rs.getString("apellidos"));
				}
			}
		}

		excursion.setIdsProfesores(ids);
		excursion.setNombresProfesores(nombres);
	}

	private void insertarProfesores(Connection con, Integer idExcursion, List<Integer> idsProfesores)
			throws SQLException {
		String sql = "INSERT INTO profesoresAcomp (idProf, idExcur) VALUES (?, ?)";

		try (PreparedStatement ps = con.prepareStatement(sql)) {
			for (Integer idProf : idsProfesores) {
				ps.setInt(1, idProf);
				ps.setInt(2, idExcursion);
				ps.addBatch();
			}
			ps.executeBatch();
		}
	}

	private void eliminarProfesores(Connection con, Integer idExcursion) throws SQLException {
		String sql = "DELETE FROM profesoresAcomp WHERE idExcur = ?";

		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, idExcursion);
			ps.executeUpdate();
		}
	}
}
