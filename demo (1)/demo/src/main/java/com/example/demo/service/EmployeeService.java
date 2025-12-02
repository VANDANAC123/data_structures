package com.example.demo.service;

import com.example.demo.Entity.Employee;
import com.example.demo.customAnnotation.MyNewCustomAnnotation;
import com.example.demo.dto.Employeedto;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@MyNewCustomAnnotation(value = "Employee Service Annotation")
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public  void createEmployee(Employeedto employeeDetails) {
        Employee employee =new Employee();
        employee.setEmail(employeeDetails.getEmail());
        employee.setName(employeeDetails.getName());
        employeeRepository.save(employee);
    }

    public Employee updateEmployee(Employeedto employeeDetails) {
        Optional<Employee> employee= employeeRepository.findById(employeeDetails.getId());
        if(!employee.isEmpty()){
            Employee employees = new Employee();
            employees.setId(employeeDetails.getId());
            employees.setName(employeeDetails.getName());
            employees.setEmail(employeeDetails.getEmail());
            return employeeRepository.save(employees);
        }
        return null;
    }


    public Employee getEmployee(int id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isPresent()) {
            return employee.get();
        } else {
            throw new RuntimeException("Employee not found with id: " + id);
        }

    }

    public List<Employee> getAllEmployee() {

        ArrayList<Employee> result= (ArrayList<Employee>) employeeRepository.findAll();

        return result;



    }
}
