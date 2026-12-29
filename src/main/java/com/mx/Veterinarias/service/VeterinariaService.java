package com.mx.Veterinarias.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mx.Veterinarias.dao.VeterinariaDao;
import com.mx.Veterinarias.dto.ResponsableDto;
import com.mx.Veterinarias.dto.Respuesta;
import com.mx.Veterinarias.entidad.Veterinaria;
import com.mx.Veterinarias.openFeing.ResponsableOpenFeing;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class VeterinariaService {
	
	final VeterinariaDao veterinariaDao;
	final ResponsableOpenFeing responsableOpen;
	
	VeterinariaService(VeterinariaDao veterinariaDao, ResponsableOpenFeing responsableOpen){
		this.veterinariaDao=veterinariaDao;
		this.responsableOpen=responsableOpen;
	}
	
	public ResponseEntity<?>listar(){
		List<Veterinaria> veterinaria = veterinariaDao.findAll();
		if(veterinaria.isEmpty()) {
			return ResponseEntity.noContent().build();	
		}
		return ResponseEntity.status(200).body(veterinariaDao.findAll());
	}
	
	public ResponseEntity<?>buscarPorId(int idVeterinaria){
		Veterinaria veterinaria = veterinariaDao.findById(idVeterinaria).orElse(null);
		if(veterinaria == null) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.status(200).body(veterinaria);
	}
	
	public ResponseEntity<?>buscarPorNombre(String nombre){
		Veterinaria veterinaria = veterinariaDao.findByNombre(nombre).orElse(null);
		if(veterinaria == null) {
			return ResponseEntity.status(404).build();
		}
		return ResponseEntity.status(200).body(veterinaria);
		
	}
	
	public Respuesta guardar(Veterinaria veterinaria) {
		if(veterinariaDao.existsById(veterinaria.getIdVeterinaria())) {
			return new Respuesta("No se creo por que el id de veterinaria ya existe", false, veterinaria.getIdVeterinaria());
		}
		
		if(veterinariaDao.existsByNombreIgnoreCase(veterinaria.getNombre())) {
			return new Respuesta("No se creo por que nombre ya existe", false, veterinaria.getNombre());
		}
		
		veterinariaDao.save(veterinaria);
		return new Respuesta("Se creo veterrinaria correctamente", true, veterinaria);
	}
	
	public Respuesta editar(Veterinaria veterinaria) {
		if(!veterinariaDao.existsById(veterinaria.getIdVeterinaria())) {
			return new Respuesta("El id solicitado no existe", true, veterinaria);	
		}
		
		veterinariaDao.save(veterinaria);
		return new Respuesta("Se modifico veterinaria correctamente", true, veterinaria);
	}
	
	@CircuitBreaker(name = "guardar", fallbackMethod = "fallbackIdVeterinaria")
	public Respuesta eliminar (int idVeterinaria) {
		Veterinaria veterinaria = veterinariaDao.findById(idVeterinaria).orElse(null);
		if(veterinaria == null) {
			return new Respuesta("El id solicitado no existe", false, idVeterinaria);
		}
		
		List<ResponsableDto> responsable = responsableOpen.buscarPorVeterinaria(idVeterinaria);
		if(responsable != null) {
			return new Respuesta("No se puede eliminar por que tiene un Responsable asociado", false, idVeterinaria);
		}
		
		veterinariaDao.delete(veterinaria);
		return new Respuesta("Se elimino veterinaria correctamente", true, veterinaria);
	}
	
	//
	public Respuesta fallbackIdVeterinaria(int idVeterinaria, Throwable t) {
		return new Respuesta("Una disculpa el servicio no esta disponible", false, t.getMessage());
	}

}
