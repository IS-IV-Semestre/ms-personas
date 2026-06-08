package com.empresa.application.port.in;

import java.util.List;

import com.empresa.domain.modelo.dto.Persona;

public interface PersonaPortIn {
	List<Persona> viewPersonaMayoresEdad();
}
