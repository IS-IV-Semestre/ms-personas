package com.empresa.application.usecase.persona;

import java.util.List;

//import org.springframework.stereotype.Service;

import com.empresa.domain.modelo.dto.Persona;
import com.empresa.application.port.in.PersonaPortIn;
import com.empresa.application.port.out.PersonaPortOut;
import com.empresa.domain.service.PersonaService;

//@Service
public class PersonaUseCase implements PersonaPortIn{
	private final PersonaService personaService;
	private final PersonaPortOut personaPortOut;

	public PersonaUseCase(PersonaService personaService, PersonaPortOut personaPortOut) {
		super();
		this.personaService = personaService;
		this.personaPortOut = personaPortOut;
	}

	@Override
	public List<Persona> viewPersonaMayoresEdad() {
		List<Persona> personas = personaPortOut.getPersona();
		return personaService.getPersonaMayoresEdad(personas);
	}

}
