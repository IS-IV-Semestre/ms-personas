package com.empresa.domain.modelo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
/**
 * @author Carlos Jose Caceres Ochoa
 * clase mapeadores dto dominio de Persona
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Persona {
	private Long id;
	private String nombre;
	private String apellido;
	private int edad;
}
