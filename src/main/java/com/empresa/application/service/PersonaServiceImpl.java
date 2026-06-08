package com.empresa.domain.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//import org.springframework.stereotype.Service;

import com.empresa.domain.modelo.dto.Persona;

//@Service
public class PersonaServiceImpl implements PersonaService{

	/**
	 * logica de negocio filtra son mayores a 18 años
	 */
	@Override
	public List<Persona> getPersonaMayoresEdad(List<Persona> personas) {
		return personas.stream().filter(p->p.getEdad()>=18)
			   .collect(Collectors.toList());
	}
}
