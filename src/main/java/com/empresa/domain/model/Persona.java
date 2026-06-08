package com.empresa.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

/**
 * @author Carlos Jose Caceres Ochoa
 * clase mapeadores dto dominio de Persona
 */
@Entity
@Table(name = "persona")
@Data
public class Persona {
	@Id
	private String id;

	@NotEmpty(message = "El nombre no puede estar vacio")
	private String nombre;

	@NotEmpty(message = "El apellido no puede estar vacio")
	private String apellido;

	@NotEmpty(message = "La edad no puede estar vacia")
	private int edad;
}
