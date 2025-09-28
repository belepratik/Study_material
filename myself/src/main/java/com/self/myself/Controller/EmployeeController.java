package com.self.myself.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.self.myself.entity.Employee;
import com.self.myself.exception.ResourceNotFoundException;
import com.self.myself.service.serviceImpl;

@RestController
public class EmployeeController {

    @Autowired
    private serviceImpl employeeService;

    @GetMapping("/emp")
    public List<Employee> getEmployee() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/emp/{id}")
    public List<Employee> getEmployeeById(@PathVariable int id) {
        List<Employee> employees = employeeService.getEmpById(id);
        if (employees.isEmpty()) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        return employees;
    }

    @PostMapping("/emp")
    public Employee addEmployee(@RequestBody Employee emp) {
        return employeeService.addEmployee(emp);
    }
    
}
