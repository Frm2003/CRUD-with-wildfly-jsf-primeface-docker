package org.eclipse.jakarta.hello.application.services;

import java.util.List;

import org.eclipse.jakarta.hello.domain.entity.Person;

public interface IPersonService {
	List<Person> findAll();
	List<Person> findPaginated(int offset, int limit);
	List<Person> findPaginatedFilteredByNome(int offset, int limit, String nome);
	void create(Person person);
	void update(Person person);
	void delete(Person person);
    long countAll();
    long countFilteredByNome(String nome);
    Person findById(Integer id);
}
