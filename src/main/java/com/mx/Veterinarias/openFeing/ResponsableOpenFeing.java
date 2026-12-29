package com.mx.Veterinarias.openFeing;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.Veterinarias.dto.ResponsableDto;

@FeignClient(name = "Responsables", url="http://localhost:9002", path="/responsables")
public interface ResponsableOpenFeing {
	
	@GetMapping("buscarPorVeterinaria/{idVeterinaria}")
	List<ResponsableDto>buscarPorVeterinaria(@PathVariable("idVeterinaria")int idVeterinaria);

}
