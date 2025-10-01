package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.dto.PersonaDto;

public class PersonaService {

	private List<PersonaDto> personas;

	public PersonaService() {
		super();
		this.personas = new ArrayList<>();
	}

	public void crearPersona(PersonaDto personaDto) {
		this.personas.add(personaDto);
	}
	
	
	public List<PersonaDto> consultarPersonas(){
		return personas;
	}
	
	
	
	public PersonaDto  consultarPersonaPorTipoDocumentoYDocumento(String documento) {
		for (PersonaDto persona : personas) {
			if (persona.getDocumento().equals(documento)) {
				return persona;
			}
		}
		return null;
	}
	
	

}
