package model;

import java.sql.Date;
import java.util.List;

public class Excursion {
	private Integer id;
	private String destino;
	private int duracion;
	private Date fecha;
	private int importe;
	private List<Integer> idsProfesores;
	private List<String> nombresProfesores;
	private Integer idGrupo;
	private String grupoNombre;
	private String estado;

	// Constructor completo para find
	public Excursion(Integer id, String destino, int duracion, Date fecha, int importe, List<Integer> idsProfesores,
			List<String> nombresProfesores, Integer idGrupo, String grupoNombre, String estado) {
		super();
		this.id = id;
		this.destino = destino;
		this.duracion = duracion;
		this.fecha = fecha;
		this.importe = importe;
		this.idsProfesores = idsProfesores;
		this.nombresProfesores = nombresProfesores;
		this.idGrupo = idGrupo;
		this.grupoNombre = grupoNombre;
		this.estado = estado;
	}

	// Constructor para crear (Sin los nombres de los grupos ni profesores)
	public Excursion(String destino, int duracion, Date fecha, int importe, List<Integer> idsProfesores,
			Integer idGrupo, String estado) {
		super();
		this.destino = destino;
		this.duracion = duracion;
		this.fecha = fecha;
		this.importe = importe;
		this.idsProfesores = idsProfesores;
		this.idGrupo = idGrupo;
		this.estado = estado;
	}

	// Constructor para actualizar
	public Excursion(Integer id, String destino, int duracion, Date fecha, int importe, List<Integer> idsProfesores,
			Integer idGrupo, String estado) {
		super();
		this.id = id;
		this.destino = destino;
		this.duracion = duracion;
		this.fecha = fecha;
		this.importe = importe;
		this.idsProfesores = idsProfesores;
		this.idGrupo = idGrupo;
		this.estado = estado;
	}

	// Constructor para que una vez se ponga reseña se actualice el estado
	public Excursion(Integer id, String estado) {
		super();
		this.id = id;
		this.estado = estado;
	}

	public Excursion() {
		super();
	}

	@Override
	public String toString() {
		return "Excursión con id=" + id + ",\n destino=" + destino + ",\n duracion=" + duracion + ",\n fecha=" + fecha
				+ ",\n importe=" + importe + ",\n nombresProfesores=" + nombresProfesores + "\n grupoNombre=" + grupoNombre
				+ ",\n estado=" + estado;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public int getDuracion() {
		return duracion;
	}

	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public int getImporte() {
		return importe;
	}

	public void setImporte(int importe) {
		this.importe = importe;
	}

	public List<Integer> getIdsProfesores() {
		return idsProfesores;
	}

	public void setIdsProfesores(List<Integer> idsProfesores) {
		this.idsProfesores = idsProfesores;
	}

	public List<String> getNombresProfesores() {
		return nombresProfesores;
	}

	public void setNombresProfesores(List<String> nombresProfesores) {
		this.nombresProfesores = nombresProfesores;
	}

	public Integer getIdGrupo() {
		return idGrupo;
	}

	public void setIdGrupo(Integer idGrupo) {
		this.idGrupo = idGrupo;
	}

	public String getGrupoNombre() {
		return grupoNombre;
	}

	public void setGrupoNombre(String grupoNombre) {
		this.grupoNombre = grupoNombre;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

}
