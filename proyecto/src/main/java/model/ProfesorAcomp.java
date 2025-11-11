package model;

import java.sql.Date;

public class ProfesorAcomp extends Profesor {
	private Integer idExcur;

	// Constructor completo
	public ProfesorAcomp(Integer id, String nombre, String apellidos, Date nacimiento, int telf, Integer idExcur) {
		super(id, nombre, apellidos, nacimiento, telf);
		this.idExcur = idExcur;
	}

	// Constructor vacío
	public ProfesorAcomp(Integer id, String nombre, String apellidos, Date nacimiento, int telf) {
		super(id, nombre, apellidos, nacimiento, telf);
	}

	public Integer getIdExcur() {
		return idExcur;
	}

	public void setIdExcur(Integer idExcur) {
		this.idExcur = idExcur;
	}

}
