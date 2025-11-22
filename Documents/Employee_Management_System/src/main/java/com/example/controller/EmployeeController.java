package com.example.controller;


import com.example.model.Employee;
import com.example.serviceIMPL.EmployeeServiceIMPL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
    @Autowired
    private EmployeeServiceIMPL empservice;


    @GetMapping("/home")
    public String homepage() {
        return "WELCOME TO EMPLOYEE MANAGEMENT";
    }


    @PostMapping("/addEmp")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {

        Employee emp = empservice.addEmployee(employee);

        return new ResponseEntity<Employee>(emp, HttpStatus.CREATED);
    }


    @DeleteMapping("/removeEmp/{id}")
    public ResponseEntity<String> removeEmployee(@PathVariable int id) {
        return new ResponseEntity<>(empservice.removeEmployee(id), HttpStatus.OK);
    }


    @GetMapping("/findEmp/{id}")
    public ResponseEntity<Optional<Employee>> findEmployeeById(@PathVariable int id) {
        Optional<Employee> emps = empservice.findEmpById(id);
        return new ResponseEntity<Optional<Employee>>(emps, HttpStatus.ACCEPTED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Employee>> listOfEmployee() {
        List<Employee> lEmp = empservice.getAllEmployee();
        return new ResponseEntity<List<Employee>>(lEmp, HttpStatus.ACCEPTED);
    }

    @PutMapping("/updateEmp/{id}")
    public ResponseEntity<String> updateEmpById(
            @PathVariable int id,
            @RequestBody Employee updatedEmp) {

        String message = empservice.updateEmp(id, updatedEmp);
        return ResponseEntity.ok(message);
    }


}
