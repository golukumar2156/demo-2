package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.modal.Employee;

public interface EmpRepository extends JpaRepository<Employee, Long> {

	boolean existsByName(String name);
  
}
