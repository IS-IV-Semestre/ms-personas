package com.empresa.domain.service;

import java.util.List;

import com.empresa.domain.modelo.dto.Persona;

public interface PersonaService {
	List<Persona> getPersonaMayoresEdad(List<Persona> personas);
}
