package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepositoryJdbc;

@Service
public class PersonServiceJdbc {

	@Autowired
	private PersonRepositoryJdbc personRepository;

	public List<Person> getAllPersons() {
		return personRepository.findAll();
	}

	public Optional<Person> getPersonById(int id) {
		return personRepository.findById(id);
	}

	public Person savePerson(Person person) {
		return personRepository.save(person);
	}

	public int updatePerson(Person person) {
		return personRepository.update(person);
	}

	public int deletePerson(int id) {
		return personRepository.deleteById(id);
	}
}
