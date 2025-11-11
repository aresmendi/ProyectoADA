package model;

import java.sql.Date;

public class Profesor {
	private Integer id;
	private String nombre;
	private String apellidos;
	private Date nacimiento;
	private int telf;

	// Constructor completo
	public Profesor(Integer id, String nombre, String apellidos, Date nacimiento, int telf) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.nacimiento = nacimiento;
		this.telf = telf;
	}

	// Para crear-actualizar
	public Profesor(String nombre, String apellidos, Date nacimiento, int telf) {
		super();
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.nacimiento = nacimiento;
		this.telf = telf;
	}

	public Profesor() {
		super();
	}

	@Override
	public String toString() {
		return "Profesores [id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + ", nacimiento=" + nacimiento
				+ ", telf=" + telf + "]";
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

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public Date getNacimiento() {
		return nacimiento;
	}

	public void setNacimiento(Date nacimiento) {
		this.nacimiento = nacimiento;
	}

	public int getTelf() {
		return telf;
	}

	public void setTelf(int telf) {
		this.telf = telf;
	}

}
