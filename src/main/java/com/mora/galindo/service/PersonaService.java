package com.mora.galindo.service;

import java.util.ArrayList;
import java.util.List;
//Anotación que indica que esta clase pertenece a la capa de servicio
import org.springframework.stereotype.Service;

import com.mora.galindo.model.Persona;
import com.mora.galindo.repository.PersonaRepository;


@Service
public class PersonaService {
	
	private final PersonaRepository repo = new PersonaRepository();
	
	
	
	public PersonaService() {
		
	}

	public List<Persona> obtenerTodas(){
		return repo.findAll();
	}
	
	public void guardar(Persona dto) {
		repo.save(dto);
	}
	
	public Persona buscarPorId(long id) {
		
		 // Se usa Stream para filtrar la lista y encontrar coincidencia
		return repo.findAll().stream().filter(p->p.getId().equals(id)).findFirst().orElse(null);
		
	}
	// Método que actualiza una persona existente
	public boolean actualizar(Long id, Persona mod) {
		Persona existe = buscarPorId(id);
		if(existe != null) {
			// Se actualizan los datos con los nuevos valores
			existe.setId(mod.getId());
			existe.setEdad(mod.getEdad());
			existe.setNombre(mod.getNombre());
			return true;
		}
		
		return false;
	}
	
	public boolean eleminar(Long id) {
		
		if(buscarPorId(id) != null) {
			repo.delete(id);
			return true;
		}
		return false;
	}

}
