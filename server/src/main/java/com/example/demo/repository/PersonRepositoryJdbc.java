package com.example.demo.repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Person;

@Repository
public class PersonRepositoryJdbc {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public List<Person> findAll() {
		String sql = "SELECT * FROM person";
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Person.class));
	}

	public Optional<Person> findById(int id) {
		String sql = "SELECT * FROM person WHERE id = ?";
		List<Person> result = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Person.class), id);
		return result.stream().findFirst();
	}

	public Person save(Person person) {
		String sql = "INSERT INTO person (name, age) VALUES (?, ?)";
		KeyHolder keyHolder = new GeneratedKeyHolder();

		jdbcTemplate.update(connection -> {
			PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, person.getName());
			ps.setInt(2, person.getAge());
			return ps;
		}, keyHolder);

		if (keyHolder.getKey() != null) {
			person.setId(keyHolder.getKey().intValue());
		}
		return person;
	}

	public int update(Person person) {
		String sql = "UPDATE person SET name = ?, age = ? WHERE id = ?";
		return jdbcTemplate.update(sql, person.getName(), person.getAge(), person.getId());
	}

	public int deleteById(int id) {
		String sql = "DELETE FROM person WHERE id = ?";
		return jdbcTemplate.update(sql, id);
	}
}
