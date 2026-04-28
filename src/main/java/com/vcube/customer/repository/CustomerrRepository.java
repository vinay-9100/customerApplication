package com.vcube.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.customer.model.Customerr;

@Repository
public interface CustomerrRepository extends JpaRepository<Customerr, Long> {

}
