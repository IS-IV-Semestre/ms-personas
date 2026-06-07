package com.empresa.insfracture.web.controller;

//import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.domain.modelo.dto.Persona;
import com.empresa.application.port.in.PersonaPortIn;
import com.empresa.insfracture.config.parametros.Parametros;
import com.empresa.insfracture.web.response.ApiResponse;

@RestController
@RequestMapping(Parametros.REQUEST_MAPPING_PERSONA_VIEW)
@CrossOrigin("*")
public class PersonaViewController {
	private final PersonaPortIn personaPortIn;

	public PersonaViewController(PersonaPortIn personaPortIn) {
		super();
		this.personaPortIn = personaPortIn;
	}
	@GetMapping(Parametros.GET_MAPPING_MAYORES_EDAD)
	public ResponseEntity<ApiResponse<List<Persona>>> getPersona(){
		try {
			List<Persona> personas = personaPortIn.viewPersonaMayoresEdad();
			//List<Persona> personas = null;
			if(personas.isEmpty()) {
				return ResponseEntity.ok(ApiResponse.success(null, Parametros.MENSAJE_LISTA_VACIA));
			}
			return ResponseEntity.ok(ApiResponse.success(personas, Parametros.MENSAJE_LISTA_OBTENIDA));
		}
		catch(Exception e) {
			return ResponseEntity.internalServerError().body(ApiResponse.error(Parametros.TIPO_ERROR,
																				Parametros.MENSAJE_ERROR));
		}
	}
	
}
