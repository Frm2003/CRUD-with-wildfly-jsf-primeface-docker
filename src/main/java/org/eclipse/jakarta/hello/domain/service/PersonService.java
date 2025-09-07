package org.eclipse.jakarta.hello.domain.service;

import java.util.List;

import org.eclipse.jakarta.hello.application.services.IPersonService;
import org.eclipse.jakarta.hello.domain.entity.Person;
import org.eclipse.jakarta.hello.domain.repository.IPersonDao;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PersonService implements IPersonService {
	
	@Inject
	private IPersonDao personDao;
	
	@Override
	public List<Person> findAll() {
		return this.personDao.findAll();
	}

	@Override
	public List<Person> findPaginated(int offset, int limit) {
		return this.personDao.findPaginated(offset, limit);
	}
	
	@Override
	public List<Person> findPaginatedFilteredByNome(int offset, int limit, String nome) {
		return this.personDao.findPaginatedFilteredByNome(offset, limit, nome);
	}
	
	@Override
	public Person findById(Integer id) {
		return this.personDao.findById(id);
	}
	
	@Override
	public void create(Person person) {
		this.personDao.save(person);
	}
	
	@Override
    public void update(Person person) {
        this.personDao.save(person);
    }

	@Override
	public long countAll() {
		return this.personDao.countAll();
	}

	@Override
	public long countFilteredByNome(String nome) {
		return this.personDao.countFilteredByNome(nome);
	}

	@Override
	public void delete(Person person) {
		this.personDao.delete(person);
	}
	
}
