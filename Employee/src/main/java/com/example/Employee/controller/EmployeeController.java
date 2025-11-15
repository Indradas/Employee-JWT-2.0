package com.example.Employee.controller;


import com.example.Employee.entity.Employee;
import com.example.Employee.service.EmployeeServiceInterface;
import com.example.Employee.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/code")
//localhost:8080/code/all ---> user --- f639f9d3-307f-42fd-87cc-d31004ed1648
public class EmployeeController {

    @Autowired
    private EmployeeServiceInterface employeeServiceInterface;

    @Autowired
    private MailService mailService;

    @GetMapping("/currentuser")
    public String currentUser(Principal principal){
        return principal.getName();
    }


    @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee){
        Employee emp=employeeServiceInterface.saveEmployee(employee);

        if (emp.getEmail() != null && !emp.getEmail().isEmpty()) {
            mailService.sendSimpleEmail(
                    emp.getEmail(),
                    "Welcome, " + emp.getName(),
                    "Hello " + emp.getName() + ",\n\nWelcome to the company!"
            );
        }

        return  new ResponseEntity<Employee>(emp, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Employee>> getAll(){
        List<Employee> listOfAllEmployee = employeeServiceInterface.getAllEmployee();
        return new ResponseEntity<List<Employee>> (listOfAllEmployee, HttpStatus.OK);
    }

    @GetMapping("/emp/{empid}")
    public ResponseEntity<Employee> getById(@PathVariable("empid") Long empidL){
        Employee empId=employeeServiceInterface.getEmpById(empidL);
        return new ResponseEntity<Employee>(empId,HttpStatus.OK);
    }

    @DeleteMapping("/delete/{empid}")
    public ResponseEntity<Void> deleteById(@PathVariable("empid") Long empidL){
        employeeServiceInterface.deleteById(empidL);
        return new ResponseEntity<Void> (HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/all")
    public ResponseEntity<Void> deleteAll(){
        employeeServiceInterface.deleteAll();
        return new ResponseEntity<Void> (HttpStatus.ACCEPTED);
    }


    @PutMapping("/update/{empid}")
    public ResponseEntity<Employee> updateEmployee(@RequestBody Employee employee,@PathVariable Long empidL){
        Employee updateEmp=employeeServiceInterface.updateEmployee(empidL,employee);
        return new ResponseEntity<Employee> (updateEmp,HttpStatus.OK);

    }

}
