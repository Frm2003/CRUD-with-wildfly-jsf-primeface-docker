package org.eclipse.jakarta.hello.infra.repository;

import java.util.List;

import org.eclipse.jakarta.hello.domain.entity.Contact;
import org.eclipse.jakarta.hello.domain.repository.IContactDao;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ContactDao implements IContactDao {

	@PersistenceContext(unitName = "defaultPU")
    private EntityManager em;
	
	@Transactional
	@Override
	public void save(Contact entity) {
		if (entity.getId() == null) {
            em.persist(entity);
        } else {
            em.merge(entity);
        }
	}

	@Override
	public Contact findById(Integer id) {
		return em.find(Contact.class, id);
	}

	@Override
	public List<Contact> findAll() {
		return em.createQuery("SELECT c FROM contacts c", Contact.class).getResultList();
	}

	@Transactional
	@Override
	public void delete(Contact entity) {
		Contact managed = em.contains(entity) ? entity : em.merge(entity);
        em.remove(managed);
		
	}

}
