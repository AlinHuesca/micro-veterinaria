package com.mx.Veterinarias.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Veterinarias.dto.Respuesta;
import com.mx.Veterinarias.entidad.Veterinaria;
import com.mx.Veterinarias.service.VeterinariaService;

@RestController
@RequestMapping("veterinarias")
//@CrossOrigin
public class VeterinariaController {

	final VeterinariaService veterinariaService;
	
	VeterinariaController(VeterinariaService veterinariaService){
		this.veterinariaService=veterinariaService;
	}
	
	@GetMapping("listar")
	public ResponseEntity<?>listar(){
		return veterinariaService.listar();
	}
	
	@GetMapping("buscarId/{idVeterinaria}")
	public ResponseEntity<?> buscarPorId(@PathVariable("idVeterinaria")int idVeterinaria){
		return veterinariaService.buscarPorId(idVeterinaria);
	}
	
	@GetMapping("buscarPorNombre/{nombre}")
	public ResponseEntity<?>buscarPorNombre(@PathVariable("nombre") String nombre){
		return veterinariaService.buscarPorNombre(nombre);
	}
	
	@PostMapping("guardar")
	public Respuesta guardar(@RequestBody Veterinaria veterinaria) {
		return veterinariaService.guardar(veterinaria);
	}
	
	@PutMapping("editar")
	public Respuesta editar(@RequestBody Veterinaria veterinara) {
		return veterinariaService.editar(veterinara);
	}
	
	@GetMapping("eliminar/{idVeterinaria}")
	public Respuesta eliminar(@PathVariable("idVeterinaria") int idVeterinaria) {
		return veterinariaService.eliminar(idVeterinaria);
	}
	
}
