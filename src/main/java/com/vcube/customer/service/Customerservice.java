package com.vcube.customer.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.customer.model.Customerr;
import com.vcube.customer.repository.CustomerrRepository;

@Service

public class Customerservice {

	@Autowired
	CustomerrRepository customerREpo;

	// insert
	public Customerr insertCustomer(Customerr customer) {
		return customerREpo.save(customer);
	}

	// getData
	public List<Customerr> getAllCustomers() {
		return customerREpo.findAll();
	}

	// Edit
	public Customerr editCustomer(Long id) {
		return customerREpo.findById(id).orElse(null);
	}

	// Update
	public Customerr customerUpdate(Customerr customer) {
		return customerREpo.save(customer);
	}

	// DELETE
	public void deleteCustomer(Long id) {
		customerREpo.deleteById(id);
	}

}
