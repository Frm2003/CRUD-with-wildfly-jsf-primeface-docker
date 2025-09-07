package org.eclipse.jakarta.hello.infra.repository;

import java.util.List;

import org.eclipse.jakarta.hello.domain.entity.Person;
import org.eclipse.jakarta.hello.domain.repository.IPersonDao;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PersonDao implements IPersonDao {

	@PersistenceContext(unitName = "defaultPU")
	private EntityManager em;

	@Transactional
	@Override
	public void save(Person entity) {
		if (entity.getId() == null) {
			em.persist(entity);
		} else {
			em.merge(entity);
		}
	}

	@Override
	public Person findById(Integer id) {
		return em.find(Person.class, id);
	}

	@Override
	public List<Person> findAll() {
		return em.createQuery("SELECT p FROM Person p", Person.class).getResultList();
	}

	@Transactional
	@Override
	public void delete(Person entity) {
		Person managed = em.contains(entity) ? entity : em.merge(entity);
		em.remove(managed);
	}

	@Transactional
	@Override
	public List<Person> findPaginated(int offset, int limit) {
		return em.createQuery("SELECT p FROM Person p", Person.class).setFirstResult(offset).setMaxResults(limit)
				.getResultList();
	}

	@Transactional
	public List<Person> findPaginatedFilteredByNome(int offset, int limit, String nome) {
		String jpql = "SELECT p FROM Person p WHERE 1=1";

		if (nome != null && !nome.isEmpty()) {
			jpql += " AND LOWER(p.nome) LIKE LOWER(CONCAT('%', :nome, '%'))";
		}

		var query = em.createQuery(jpql, Person.class);

		if (nome != null && !nome.isEmpty()) {
			query.setParameter("nome", nome);
		}

		return query.setFirstResult(offset).setMaxResults(limit).getResultList();
	}
	
	@Override
	public long countAll() {
		return em.createQuery("SELECT COUNT(p) FROM Person p", Long.class).getSingleResult();
	}
	
	public long countFilteredByNome(String nome) {
	    String jpql = "SELECT COUNT(p) FROM Person p WHERE 1=1";

	    if (nome != null && !nome.isEmpty()) {
	        jpql += " AND LOWER(p.nome) LIKE LOWER(CONCAT('%', :nome, '%'))";
	    }

	    var query = em.createQuery(jpql, Long.class);

	    if (nome != null && !nome.isEmpty()) {
	        query.setParameter("nome", nome);
	    }

	    return query.getSingleResult();
	}

}
