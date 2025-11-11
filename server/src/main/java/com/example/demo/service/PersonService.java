package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepository;

@Service
public class PersonService {

	@Autowired
	private PersonRepository personRepository;

	// Ottieni tutti i person
	public List<Person> getAllPersons() {
		return personRepository.findAll();
	}

	// Ottieni person per id
	public Optional<Person> getPersonById(int id) {
		return personRepository.findById(id);
	}

	// Salva un nuovo person
	public Person savePerson(Person person) {
		return personRepository.save(person);
	}

	// Aggiorna un person esistente
	public Person updatePerson(Person person) {
		return personRepository.save(person);
	}

	// Elimina un person per id
	public void deletePerson(int id) {
		personRepository.deleteById(id);
	}
}
