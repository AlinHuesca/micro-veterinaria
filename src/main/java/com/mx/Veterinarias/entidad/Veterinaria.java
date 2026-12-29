package com.mx.Veterinarias.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "VETERINARIA")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Veterinaria {
	
	@Id
	@Column(name = "ID_VETERINARIA")
	private int idVeterinaria;
	@Column(name = "NOMBRE_VETERINARIA")
	private String nombre;
	@Column(name = "DIRECCION")
	private String direccion;
	@Column(name = "TELEFONO")
	private String telefono;

}
