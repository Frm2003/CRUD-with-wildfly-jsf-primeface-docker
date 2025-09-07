package org.eclipse.jakarta.hello.domain.repository;

import java.util.List;

import org.eclipse.jakarta.hello.domain.entity.Address;

public interface IAddressDao {
	void save(Address entity);
	Address findById(Integer id);
    List<Address> findAll();
    void delete(Address entity);
}
