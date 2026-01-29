package com.programacion.ditribuida.customers.repo;


import com.programacion.ditribuida.customers.db.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transacional
public class CustomersRepo extends JpaRepository<Customer, Integer> {
}
