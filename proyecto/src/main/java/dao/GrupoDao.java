package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.Grupo;

public class GrupoDao implements Dao<Grupo, Integer> {

	@Override
	public Integer crear(Grupo t) {

		// TODO Auto-generated method stub
		if (t == null)
			throw new IllegalArgumentException("Grupo no puede ser null");
		final String sql = "INSERT INTO grupos (nombre, etapa, numAlu) VALUES (?,?,?)";
		try (Connection con = Conexion.get();
				PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, t.getNombre());
			ps.setString(2, t.getEtapa());
			ps.setInt(3, t.getNumAlu());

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
			String msg = String.format("Error creando libro | SQLState=%s | ErrorCode=%d | Message=%s", e.getSQLState(),
					e.getErrorCode(), e.getMessage());
			throw new RuntimeException(msg, e);
		}
	}

	@Override
	public Optional<Grupo> encontrarPorId(Integer id) {
		// TODO Auto-generated method stub
		String sql = "SELECT id, nombre, etapa, numAlu FROM grupos WHERE id = ?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return Optional.of(map(rs));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error buscando autor por id", e);
		}
		return Optional.empty();
	}

	@Override
	public List<Grupo> encontrarTodos() {
		// TODO Auto-generated method stub
		List<Grupo> res = new ArrayList<>();
		String sql = "SELECT id, nombre, etapa, numAlu FROM grupos ORDER BY id";
		try (Connection con = Conexion.get();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next())
				res.add(map(rs));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error listando grupos", e);
		}
		return res;
	}

	@Override
	public boolean actualizar(Grupo t) {
		// TODO Auto-generated method stub
		String sql = "UPDATE grupos SET nombre=?, etapa=?,numAlu=? WHERE id=?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, t.getNombre());
			ps.setString(2, t.getEtapa());
			ps.setInt(3, t.getNumAlu());
			ps.setInt(4, t.getId());
			return ps.executeUpdate() == 1;
		} catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Error actualizando grupo", e);
		}
	}

	@Override
	public boolean borrar(Integer id) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM grupos WHERE id=?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);
			return ps.executeUpdate() == 1;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error borrando al grupo", e);
		}
	}

	// Métodos auxiliares
	private Grupo map(ResultSet rs) throws SQLException {
		// TODO Auto-generated method stub
		return new Grupo(rs.getInt("id"), rs.getString("nombre"), rs.getString("etapa"), rs.getInt("numAlu"));
	}
}
