package com.self.myself.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.self.myself.entity.Employee;
import com.self.myself.repository.EmpRepository;

@Service
public class serviceImpl {
    @Autowired
    private EmpRepository empRepository;

    public List<Employee> getAllEmployees() {
        return empRepository.findAll();
    }

    // public List<Employee> getEmpById() {
    //     // TODO Auto-generated method stub
    //     // throw new UnsupportedOperationException("Unimplemented method 'getEmpById'");
    //     // return 
    // }

    public List<Employee> getEmpById(int id) {
        return empRepository.findAllById(List.of(id));
    }

    public Employee addEmployee(Employee emp) {
        return empRepository.save(emp);
    }
}
