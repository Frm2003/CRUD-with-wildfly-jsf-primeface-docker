package org.eclipse.jakarta.hello.domain.repository;

import java.util.List;

import org.eclipse.jakarta.hello.domain.entity.Contact;

public interface IContactDao {
	void save(Contact entity);
	Contact findById(Integer id);
    List<Contact> findAll();
    void delete(Contact entity);
}
