package com.mx.Veterinarias.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponsableDto {
	
	private int idResponsable;
	private String nombreResponsable;
	private String contacto;

}
