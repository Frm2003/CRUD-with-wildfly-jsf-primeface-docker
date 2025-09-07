package org.eclipse.jakarta.hello.infra.repository;

import java.util.List;

import org.eclipse.jakarta.hello.domain.entity.Address;
import org.eclipse.jakarta.hello.domain.repository.IAddressDao;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class AddressDao implements IAddressDao {

	@PersistenceContext(unitName = "defaultPU")
	private EntityManager em;

	@Transactional
	@Override
	public void save(Address entity) {
		if (entity.getId() == null) {
			em.persist(entity);
		} else {
			em.merge(entity);
		}
	}

	@Override
	public Address findById(Integer id) {
		return em.find(Address.class, id);
	}

	@Override
	public List<Address> findAll() {
		return em.createQuery("SELECT a FROM addresses a", Address.class).getResultList();
	}

	@Transactional
	@Override
	public void delete(Address entity) {
		Address managed = em.contains(entity) ? entity : em.merge(entity);
		em.remove(managed);
		
	}
}
