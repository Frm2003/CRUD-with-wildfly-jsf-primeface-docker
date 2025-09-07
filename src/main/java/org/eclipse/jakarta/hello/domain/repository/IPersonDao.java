package org.eclipse.jakarta.hello.domain.repository;

import java.util.List;

import org.eclipse.jakarta.hello.domain.entity.Person;

public interface IPersonDao {
	void save(Person entity);
	Person findById(Integer id);
    List<Person> findAll();
    void delete(Person entity);
    List<Person> findPaginated(int offset, int limit);
    List<Person> findPaginatedFilteredByNome(int offset, int limit, String nome);
    long countAll();
    long countFilteredByNome(String nome);
}
