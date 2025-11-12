package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.ProfesorAcomp;

public class ProfesorAcompDao implements Dao<ProfesorAcomp, Integer> {

	@Override
	public Integer crear(ProfesorAcomp t) {
		// TODO Auto-generated method stub
		if (t == null)
			throw new IllegalArgumentException("Profesor acompañante no puede ser null");
		final String sql = "INSERT INTO profesoresAcomp (idProf,idExcur) VALUES (?,?)";
		try (Connection con = Conexion.get();
				PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setInt(1, t.getId());
			ps.setInt(2, t.getIdExcur());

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
			String msg = String.format("Error creando profesor acompañante | SQLState=%s | ErrorCode=%d | Message=%s",
					e.getSQLState(), e.getErrorCode(), e.getMessage());
			throw new RuntimeException(msg, e);
		}
	}

	@Override
	public Optional<ProfesorAcomp> encontrarPorId(Integer id) {
		// TODO Auto-generated method stub

		String sql = "SELECT p.id, p.nombre, p.apellidos, p.nacimiento, p.telf, pa.idExcur" + " FROM profesoresAcomp pa"
				+ " JOIN profesores p ON pa.idProf = p.id" + " WHERE pa.id = ?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return Optional.of(map(rs));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error buscando ProfesorAcomp por id", e);
		}
		return Optional.empty();
	}

	@Override
	public List<ProfesorAcomp> encontrarTodos() {
		// TODO Auto-generated method stub
		List<ProfesorAcomp> res = new ArrayList<>();
		String sql = "SELECT p.id, p.nombre, p.apellidos, p.nacimiento, p.telf, pa.idExcur" + " FROM profesoresAcomp pa"
				+ "	JOIN profesores p ON pa.idProf = p.id";
		try (Connection con = Conexion.get();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next())
				res.add(map(rs));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error listando profesores acompañantes", e);
		}
		return res;
	}

	@Override
	public boolean actualizar(ProfesorAcomp t) {
		// TODO Auto-generated method stub
		String sql = "UPDATE profesoresAcomp SET idExcur=? WHERE idProf=?";

		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, t.getIdExcur());
			ps.setInt(2, t.getId());
			return ps.executeUpdate() == 1;

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error actualizando profesor acompañante", e);
		}
	}

	@Override
	public boolean borrar(Integer id) {
		// TODO Auto-generated method stub
		String sql = "DELETE FROM profesoresAcomp WHERE id=?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() == 1;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error borrando al profesor acompañante", e);
		}
	}

	// Métodos adicionales

	// Buscar profesores por excursión
	public List<ProfesorAcomp> encontrarPorExcursion(Integer idExcursion) {
		List<ProfesorAcomp> res = new ArrayList<>();
		String sql = "SELECT p.id, p.nombre, p.apellidos, p.nacimiento, p.telf, pa.idExcur" + " FROM profesoresAcomp pa"
				+ "	JOIN profesores p ON pa.idProf = p.id" + " WHERE pa.idExcur = ?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, idExcursion);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next())
					res.add(map(rs));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error listando profesores acompañantes por excursión", e);
		}
		return res;
	}

	// Buscar excursiones de un profesor
	public List<Integer> encontrarExcursionesPorProfesor(Integer idProf) {
		List<Integer> res = new ArrayList<>();
		String sql = "SELECT idExcur FROM profesoresAcomp WHERE idProf = ?";
		try (Connection con = Conexion.get(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, idProf);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next())
					res.add(rs.getInt("idExcur"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error listando excursiones por profesores acompañantes", e);
		}
		return res;
	}

	// Métodos auxiliares
	private ProfesorAcomp map(ResultSet rs) throws SQLException {
		// TODO Auto-generated method stub
		return new ProfesorAcomp(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellidos"),
				rs.getDate("nacimiento"), rs.getInt("telf"), rs.getInt("idExcur"));
	}

}
