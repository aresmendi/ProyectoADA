package model;

public class Grupo {
	private Integer id;
	private String nombre;
	private String etapa;
	private int numAlu;

	// Constructor completo
	public Grupo(Integer id, String nombre, String etapa, int numAlu) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.etapa = etapa;
		this.numAlu = numAlu;
	}

	// Para crear/Actualizar (sin id)
	public Grupo(String nombre, String etapa, int numAlu) {
		super();
		this.nombre = nombre;
		this.etapa = etapa;
		this.numAlu = numAlu;
	}

	public Grupo() {
		super();
	}

	@Override
	public String toString() {
		return "Grupo [id=" + id + ", nombre=" + nombre + ", etapa=" + etapa + ", numAlu=" + numAlu + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEtapa() {
		return etapa;
	}

	public void setEtapa(String etapa) {
		this.etapa = etapa;
	}

	public int getNumAlu() {
		return numAlu;
	}

	public void setNumAlu(int numAlu) {
		this.numAlu = numAlu;
	}

}
