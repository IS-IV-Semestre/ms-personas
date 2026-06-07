package com.empresa.insfracture.config.bean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.empresa.application.usecase.persona.PersonaUseCase;
import com.empresa.application.port.in.PersonaPortIn;
import com.empresa.application.port.out.PersonaPortOut;
import com.empresa.domain.service.PersonaService;
import com.empresa.domain.service.PersonaServiceImpl;
/**
 * clase de nucleo de la aplicación configuración de Bean
 */
@Configuration
public class BeanConfig {	
	@Bean
	PersonaService personaService() {
		return new PersonaServiceImpl();
	}
	@Bean
	PersonaPortIn personaPortIn(PersonaService personaService, PersonaPortOut personaPortOut) {
		return new PersonaUseCase(personaService, personaPortOut);
	}
}
