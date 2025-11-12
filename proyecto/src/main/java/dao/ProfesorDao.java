package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Profesor;

public class ProfesorDao implements Dao<Profesor, Integer> {

	@Override
	public Integer crear(Profesor t) {
		// TODO Auto-generated method stub
		if (t == null)
			throw new IllegalArgumentException("Profesor no puede ser null");
		final String sql = "INSERT INTO profesores (nombre, apellidos, nacimiento, telf) VALUES (?,?,?,?)";
		try (Connection con = Conexion.get();
				PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, t.getNombre());
			ps.setString(2, t.getApellidos());
			ps.setDate(3, t.getNacimiento());
			ps.setInt(4, t.getTelf());

			int rows = ps.executeUpdate();
			if (rows != 1) {
				throw new RuntimeException("El INSERT no afectó exactamente a 1 fila (rows=" + rows + ")");
			}
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next()) {
					return keys.getInt(1);
				} else {
					throw new RuntimeException("No se devolvió la clave generada ¿Es id autoincremental?");
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			String msg = String.format("Error creando profesor | SQLState=%s | ErrorCode=%d | Message=%s",
					e.getSQLState(), e.getErrorCode(), e.getMessage());
			throw new RuntimeException(msg, e);
		}
	}

	@Override
	public Optional<Profesor> encontrarPorId(Integer id) {
		// TODO Auto-generated method stub
		String sql = "SELECT id, nombre, apellidos, nacimiento, telf FROM profesores WHERE id = ?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return Optional.of(map(rs));
			}
		} catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Error buscando profesor por ID", e);
		}
		return Optional.empty();
	}

	@Override
	public List<Profesor> encontrarTodos() {
		// TODO Auto-generated method stub
		List<Profesor> res = new ArrayList<>();
		String sql = "SELECT id, nombre, apellidos, nacimiento, telf FROM profesores ORDER BY id";
		try (Connection con = Conexion.get();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next())
				res.add(map(rs));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error listando profesores", e);
		}
		return res;
	}

	@Override
	public boolean actualizar(Profesor t) {
		// TODO Auto-generated method stub
		String sql = "UPDATE profesores SET nombre=?, apellidos=?,nacimiento=?,telf=? WHERE id=?";

		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, t.getNombre());
			ps.setString(2, t.getApellidos());
			ps.setDate(3, t.getNacimiento());
			ps.setInt(4, t.getTelf());
			ps.setInt(5, t.getId());
			return ps.executeUpdate() == 1;

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error actualizando profesor", e);
		}
	}

	@Override
	public boolean borrar(Integer id) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM profesores WHERE id=?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			return ps.executeUpdate() == 1;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error borrando al profesor", e);
		}
	}

	// Métodos auxiliares
	private Profesor map(ResultSet rs) throws SQLException {
		// TODO Auto-generated method stub
		return new Profesor(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellidos"),
				rs.getDate("nacimiento"), rs.getInt("telf"));
	}

}
