package co.edu.uco.libreriauco.dto;

import java.util.UUID;

import co.edu.uco.libreriauco.transversal.utilitarios.UtilTexto;


public class DepartamentoDTO {
 
	
	
	private PaisDTO paisdto;
	private UUID id;
	private String nombre;
	
	
	public DepartamentoDTO() {
		setId(null);
		setNombre(UtilTexto.VACIO);
	}
	public PaisDTO getPaisdto() {
		return paisdto;
	}
	public void setPaisdto(PaisDTO paisdto) {
		this.paisdto = paisdto;
	}
	public UUID getId() {
		return id;
	}
	public void setId(UUID id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = UtilTexto.getUtilTexto().quitarEspacioEnBlanco(nombre)
	}
	
	
}
