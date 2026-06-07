package com.empresa.insfracture.adapter.persona;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.empresa.domain.modelo.dto.Persona;
import com.empresa.application.port.out.PersonaPortOut;
import com.empresa.insfracture.persistence.repository.PersonaRepository;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class ConsultaMysqlJpaAdapter implements PersonaPortOut{
	private final PersonaRepository personaRepository;

	public ConsultaMysqlJpaAdapter(PersonaRepository personaRepository) {
		super();
		this.personaRepository = personaRepository;
	}

	//@Override
	public List<Persona> getPersona() {
		// TODO Auto-generated method stub
		log.info("Adaptador Mysql");
		return personaRepository.findAll()
			   .stream()
			   .map(e->new Persona(e.getId(),e.getNombre(),e.getApellido(),e.getEdad()))
			   .collect(Collectors.toList());
	}
	
	
}
