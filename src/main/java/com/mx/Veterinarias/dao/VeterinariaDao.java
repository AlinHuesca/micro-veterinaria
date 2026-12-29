package com.mx.Veterinarias.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Veterinarias.entidad.Veterinaria;


public interface VeterinariaDao extends JpaRepository<Veterinaria, Integer>{

	boolean existsByNombreIgnoreCase(String nombre);
	
	Optional<Veterinaria>findByNombre(String nombre);
}
