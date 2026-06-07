package com.empresa.insfracture.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.insfracture.persistence.entity.PersonaEntity;

public interface PersonaRepository extends JpaRepository<PersonaEntity, Long>{
	
}
