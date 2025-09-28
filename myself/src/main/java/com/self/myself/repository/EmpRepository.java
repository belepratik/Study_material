package com.self.myself.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.self.myself.entity.Employee;

public interface  EmpRepository extends JpaRepository<Employee, Integer> {

    
}
