package com.techline.spareparts.repository;

import com.techline.spareparts.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findFirstByEmail(String email);
    Optional<Customer> findFirstByName(String name);
}
