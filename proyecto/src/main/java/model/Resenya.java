package model;

public class Resenya {

	public static final String COLLECTION_NAME = "resenyas";
    private Integer resenyaId;
    private Integer excuId;
    private String comentario;
    private int puntuacion;
    
    //Constructor completo
    public Resenya(Integer resenyaId, Integer excuId, String comentario, int puntuacion) {
        this.resenyaId = resenyaId;
        this.excuId = excuId;
        this.comentario = comentario;
        this.puntuacion = puntuacion;
    }

    //Constructor para crear
     public Resenya(Integer excuId, String comentario, int puntuacion) {
        this.excuId = excuId;
        this.comentario = comentario;
        this.puntuacion = puntuacion;
    }
    public Resenya() {
    super();
    }
    
    @Override
   	public String toString() {
   		return "Resenya [resenyaId=" + resenyaId + ", excuId=" + excuId + ", comentario=" + comentario + ", puntuacion="
   				+ puntuacion + "]";
   	}
    public Integer getResenyaId() {
        return resenyaId;
    }

    public void setResenyaId(Integer resenyaId) {
        this.resenyaId = resenyaId;
    }

    public Integer getExcuId() {
        return excuId;
    }

    public void setExcuId(Integer excuId) {
        this.excuId = excuId;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }    
}
