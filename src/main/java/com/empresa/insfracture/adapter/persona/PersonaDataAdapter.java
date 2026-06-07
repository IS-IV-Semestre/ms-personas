package com.empresa.insfracture.adapter.persona;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.empresa.domain.modelo.dto.Persona;
import com.empresa.application.port.out.PersonaPortOut;

@Repository
public class PersonaDataAdapter{// implements PersonaPortOut{

	//@Override
	public List<Persona> getPersona() {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				List<Persona> personas = new ArrayList<>();
				personas.add(new Persona(1L, "Carlos", "Perez", 2));
		        personas.add(new Persona(2L, "Ana", "Gomez", 17));
		        personas.add(new Persona(3L, "Luis", "Martinez", 30));
		        personas.add(new Persona(4L, "Sofia", "Lopez", 15));
		        personas.add(new Persona(5L, "Pedro", "Ramirez", 40));
		        personas.add(new Persona(6L, "Maria", "Torres", 12));
		        personas.add(new Persona(7L, "Jorge", "Diaz", 18));
		        personas.add(new Persona(8L, "Lucia", "Vargas", 16));
		        personas.add(new Persona(9L, "Andres", "Castro", 2));
		        personas.add(new Persona(10L, "Camila", "Rojas", 14));
		        personas.add(new Persona(11L, "Miguel", "Morales", 22));
		        personas.add(new Persona(12L, "Valentina", "Herrera", 13));
		        personas.add(new Persona(13L, "Fernando", "Ortega", 35));
		        personas.add(new Persona(14L, "Daniela", "Silva", 2));
		        personas.add(new Persona(15L, "Ricardo", "Mendoza", 4));
		        personas.add(new Persona(16L, "Paula", "Cruz", 11));
		        personas.add(new Persona(17L, "Hugo", "Navarro", 45));
		        personas.add(new Persona(18L, "Natalia", "Reyes", 10));
		        personas.add(new Persona(19L, "Esteban", "Gutierrez", 60));
		        personas.add(new Persona(20L, "Isabella", "Pineda", 5));
				return personas;
	}

}
