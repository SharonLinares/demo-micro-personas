package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.PersonaDto;
import com.example.demo.service.PersonaService;

@RestController
@RequestMapping("personas")
public class PersonaController {

	PersonaService personaService = new PersonaService();

	@PostMapping("crear-persona")
	public void crearPersona(@RequestBody PersonaDto personaDto) {
		personaService.crearPersona(personaDto);
		System.out.println("se ha creado la persona");

	}

	@GetMapping("consultar-personas")
	public List<PersonaDto> consultarPersonas() {
		System.out.println("todas la personas ");
		return personaService.consultarPersonas();

	}

	@GetMapping("consultarPersonaPorTipoDocumentoYDocumento")
	public PersonaDto consultarPersonaPorTipoDocumentoYDocumento(@RequestParam String documento) {
		System.out.println("esta es la persona consultada por documento ");
		return personaService.consultarPersonaPorTipoDocumentoYDocumento(documento);
	}

}
