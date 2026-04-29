package com.mora.galindo.model;

import java.io.Serializable;
import java.util.Objects;

public class Persona implements Serializable {
	
	//Indetificador para la serializacion
	private static final long serialVersionUID = -6993169851499031096L;
	private Long id;
	private String nombre;
	private int edad;
	
	public Persona() {
		super();
	}

	public Persona(Long id, String nombre, int edad) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.edad = edad;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	@Override
	public int hashCode() {
		return Objects.hash(edad, id, nombre);
	}

	// Método que compara si dos objetos Persona son iguales
    // Se basa en los atributos id, nombre y edad
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return edad == other.edad && Objects.equals(id, other.id) && Objects.equals(nombre, other.nombre);
	}

	// Método que devuelve una representación en texto del objeto
	@Override
	public String toString() {
		return "Persona [id=" + id + ", nombre=" + nombre + ", edad=" + edad + "]";
	}

	
	
}
