package model;

import java.util.Date;

public class Tarea {

	private int id;
	private String titulo;
	private String descripcion;
	private String estado;
	private Date fechaCreacion;
	
	 public Tarea() {}
	 
	 public Tarea(int id, String titulo, String descripcion, String estado, Date fechaCreacion) {
	        this.id = id;
	        this.titulo = titulo;
	        this.descripcion = descripcion;
	        this.estado = estado;
	        this.fechaCreacion = fechaCreacion;
	    }

	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public String getTitulo() { return titulo; }
	    public void setTitulo(String titulo) { this.titulo = titulo; }

	    public String getDescripcion() { return descripcion; }
	    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

	    public String getEstado() { return estado; }
	    public void setEstado(String estado) { this.estado = estado; }

	    public Date getFechaCreacion() { return fechaCreacion; }
	    public void setFechaCreacion(Date fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}

