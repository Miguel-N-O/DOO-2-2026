package co.edu.uco.libreriauco.dto;

import java.util.UUID;

public class CiudadDTO {

	private DepartamentoDTO DepartamentoDTO;
	private UUID id;
	private String nombre;
	public DepartamentoDTO getDepartamentoDTO() {
		return DepartamentoDTO;
	}
	public void setDepartamentoDTO(DepartamentoDTO departamentoDTO) {
		DepartamentoDTO = departamentoDTO;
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
		this.nombre = nombre;
	}
	
}
