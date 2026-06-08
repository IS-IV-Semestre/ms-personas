package com.empresa.domain.service;

import java.util.List;

import com.empresa.domain.modelo.dto.Persona;
import org.springframework.data.repository.CrudRepository;

public interface PersonaService {
	List<Persona> getPersonaMayoresEdad(List<Persona> personas);
}
