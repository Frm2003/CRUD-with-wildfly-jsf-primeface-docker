package org.eclipse.jakarta.hello.domain.repository;

import java.util.List;

import org.eclipse.jakarta.hello.domain.entity.Document;

public interface IDocumentDao {
	void save(Document entity);
	Document findById(Integer id);
    List<Document> findAll();
    void delete(Document entity);
}
