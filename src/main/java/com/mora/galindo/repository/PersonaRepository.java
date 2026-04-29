package com.mora.galindo.repository;

import java.util.ArrayList;
import java.util.List;
//Anotación de Spring que indica que esta clase es un repositorio
//(capa de acceso a datos)
import org.springframework.stereotype.Repository;

import com.mora.galindo.model.Persona;

//Indica que esta clase gestiona el acceso a los datos
@Repository
public class PersonaRepository {

	private List<Persona> database = new ArrayList<Persona>();

	public PersonaRepository() {
		if (database.isEmpty()) {
			Persona obj = new Persona(Long.parseLong("111"), "Jose", 17);
			Persona obj1 = new Persona(Long.parseLong("222"), "Maria", 20);
			Persona obj2 = new Persona(Long.parseLong("333"), "Santiago", 20);
			Persona obj3 = new Persona(Long.parseLong("444"), "Cristal", 19);
			database.add(obj);
			database.add(obj1);
			database.add(obj2);
			database.add(obj3);
			System.out.println("crea obj");
		}
	}
	// Método que retorna todas las personas almacenadas
	public List<Persona> findAll() {

		return database;
	}
	// Método que guarda una nueva persona en la lista
	public void save(Persona dto) {
		database.add(dto);
	}
	// Método que elimina una persona por su ID
	public void delete(Long id) {

		database.removeIf(p -> p.getId().equals(id));
	}

}
