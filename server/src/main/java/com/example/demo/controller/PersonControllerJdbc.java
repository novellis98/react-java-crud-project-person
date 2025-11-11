package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Person;
import com.example.demo.service.PersonServiceJdbc;

@RestController
@RequestMapping("/api/persons/jdbc")
@CrossOrigin(origins = "http://localhost:5173")
public class PersonControllerJdbc {

	@Autowired
	private PersonServiceJdbc personService;

	@GetMapping
	public List<Person> getAll() {
		return personService.getAllPersons();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Person> getById(@PathVariable int id) {
		Optional<Person> person = personService.getPersonById(id);
		return person.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public Person create(@RequestBody Person person) {
		return personService.savePerson(person);
	}

	@PutMapping("/{id}")
	public ResponseEntity<String> update(@PathVariable int id, @RequestBody Person person) {
		person.setId(id);
		int rows = personService.updatePerson(person);
		if (rows > 0) {
			return ResponseEntity.ok("Aggiornato con successo");
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable int id) {
		int rows = personService.deletePerson(id);
		if (rows > 0) {
			return ResponseEntity.ok("Eliminato con successo");
		}
		return ResponseEntity.notFound().build();
	}
}
