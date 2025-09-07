package org.eclipse.jakarta.hello.infra.repository;

import java.util.List;

import org.eclipse.jakarta.hello.domain.entity.Document;
import org.eclipse.jakarta.hello.domain.repository.IDocumentDao;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class DocumentDao implements IDocumentDao {

	@PersistenceContext(unitName = "defaultPU")
	private EntityManager em;

	@Transactional
	@Override
	public void save(Document entity) {
		if (entity.getId() == null) {
			em.persist(entity);
		} else {
			em.merge(entity);
		}
	}

	@Override
	public Document findById(Integer id) {
		return em.find(Document.class, id);
	}

	@Override
	public List<Document> findAll() {
		return em.createQuery("SELECT d FROM documents d", Document.class).getResultList();
	}

	@Transactional
	@Override
	public void delete(Document entity) {
		Document managed = em.contains(entity) ? entity : em.merge(entity);
		em.remove(managed);
	}

}
