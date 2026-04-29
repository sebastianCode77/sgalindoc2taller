package com.mora.galindo.controller;

import java.util.List;

//Anotaciones de Spring para mapear peticiones HTTP
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mora.galindo.model.Persona;
import com.mora.galindo.service.PersonaService;

//Indica que esta clase es un controlador REST 
@RestController
//Define la ruta base para todos los endpoints → /persona
@RequestMapping("/persona")
public class PersonaController {

	// Inyección de dependencia del servicio
	private final PersonaService service;
	
	// Constructor para inicializar el servicio
	public PersonaController(PersonaService service) {
		this.service = service;
	}
	
	// Método GET → obtiene todas las personas
	@GetMapping
	public List<Persona> getPersonas(){
			return service.obtenerTodas();
	}
	
	// Método GET con parámetro → busca persona por ID
	@GetMapping("/{id}")
	public Persona getPersona(@PathVariable Long id){
		
		return service.buscarPorId(id);
	}
	
	 // Método POST → guarda una nueva persona
	@PostMapping
	public String postPersona(@RequestBody Persona p) {
		service.guardar(p);
		return "Creado";
	}
	
	// Hace un mapeo al JSON para verificar que coinsidan los atributos, luego modifica a la persona con el mismo id
	@PutMapping("/{id}")
	public String putPersona(@PathVariable Long id, @RequestBody Persona p) {
		
		return service.actualizar(id, p)? "Se actualizo Correctamente" : "No se encontro la Persona";
	}
	
	// Método DELETE → elimina una persona por ID
	@DeleteMapping("/{id}")
	public String deletePersona(@PathVariable Long id) {
		
		if(service.eleminar(id)) {
			return "Se elimino correctamente";
		}
		return "No se encontro la Persona";
	}
	
}
