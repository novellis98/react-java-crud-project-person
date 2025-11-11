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
import com.example.demo.service.PersonService;

@RestController
@RequestMapping("/api/persons")
@CrossOrigin(origins = "http://localhost:5173")
public class PersonController {

	@Autowired
	private PersonService personService;

	// GET /api/persons
	@GetMapping
	public List<Person> getAllPersons() {
		return personService.getAllPersons();
	}

	// GET /api/persons/{id}
	@GetMapping("/{id}")
	public ResponseEntity<Person> getPersonById(@PathVariable int id) {
		Optional<Person> person = personService.getPersonById(id);
		return person.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// POST /api/persons
	@PostMapping
	public Person createPerson(@RequestBody Person person) {
		return personService.savePerson(person);
	}

	// PUT /api/persons/{id}
	@PutMapping("/{id}")
	public ResponseEntity<Person> updatePerson(@PathVariable int id, @RequestBody Person personDetails) {
		Optional<Person> optionalPerson = personService.getPersonById(id);
		if (optionalPerson.isPresent()) {
			Person person = optionalPerson.get();
			person.setName(personDetails.getName());
			person.setAge(personDetails.getAge());
			return ResponseEntity.ok(personService.updatePerson(person));
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	// DELETE /api/persons/{id}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletePerson(@PathVariable int id) {
		Optional<Person> person = personService.getPersonById(id);
		if (person.isPresent()) {
			personService.deletePerson(id);
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
