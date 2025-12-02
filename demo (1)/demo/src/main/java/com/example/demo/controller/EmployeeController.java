package com.example.demo.controller;

import com.example.demo.Entity.Employee;
import com.example.demo.Utility.JWTutility;
import com.example.demo.dto.*;
import com.example.demo.service.EmployeeService;
import com.example.demo.service.LoginCredService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.List;


@RestController
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;
    @Autowired
    JWTutility jWTutility;

    @Autowired
    LoginCredService loginCredService;

    @PostMapping(value="/login" , consumes = MediaType.APPLICATION_JSON_VALUE,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> credDetails(@RequestBody Credentials credentials){
        HashMap<String,String> claims= new HashMap<>();
         claims.put("password", credentials.getPassword());
         claims.put("email", credentials.getEmail());
         claims.put("address", credentials.getAddress());
        claims.put("phoneNumber", credentials.getPhoneNumber());
        String success=  jWTutility.generateToken(credentials.getUsername(),claims);
        return ResponseEntity.status(HttpStatus.CREATED).body(success);
    }

    @PostMapping(value="/createCredentials" , consumes = MediaType.APPLICATION_JSON_VALUE,produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> createCred(@RequestBody Credentials credentials){
       String result= loginCredService.createLoginCredentials(credentials);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PostMapping(value = "/create" ,consumes = MediaType.APPLICATION_JSON_VALUE)
    public void createEmployee(@RequestBody Employeedto employeeDetails) {
        employeeService.createEmployee(employeeDetails);
    }

    @PutMapping(value="/update" ,consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Employee> updateEmployee(@RequestBody Employeedto employeeDetails) {
        Employee employee = employeeService.updateEmployee(employeeDetails);
        return ResponseEntity.status(HttpStatus.OK).body(employee);
    }

    @Operation (
        summary = "Get Employee by ID",
        description = "Fetches an employee's details using their ID",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Employee found"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Employee not found"
                    ),
                    @ApiResponse(
                            responseCode = "403",
                            description = "method is invalid"
                    )

            }

    )
    @GetMapping(value="/getEmployee/{id}" , produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Employee> getEmployee1(@PathVariable int id) {
        Employee employee = employeeService.getEmployee(id);
        return ResponseEntity.status(HttpStatus.OK).body(employee);
    }
    @GetMapping(value="/getAllEmployees", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Employee>> getAllEmployees1() {
        List<Employee> employee = employeeService.getAllEmployee();
        return ResponseEntity.status(HttpStatus.OK).body(employee);
    }

    @GetMapping(value="/getAllCredentials", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Credentials>> getAllCred() {
        List<Credentials> cred = loginCredService.getAllCred();
        return ResponseEntity.status(HttpStatus.OK).body(cred);
    }

}
