package com.example.Employee.service;


import com.example.Employee.entity.Employee;
import com.example.Employee.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService implements EmployeeServiceInterface{

    @Autowired
    private EmployeeRepo employeeRepo;


    @Override
    public Employee saveEmployee(Employee employee) {
        Employee saveEmployee=employeeRepo.save(employee);
        return saveEmployee;
    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepo.findAll();
    }

    @Override
    public Employee getEmpById(Long empidL) {
        return employeeRepo.findById(empidL).get();
    }

    @Override
    public void deleteById(Long empidL) {
        employeeRepo.deleteById(empidL);
    }

    @Override
    public void deleteAll() {
        employeeRepo.deleteAll();
    }

    @Override
    public Employee updateEmployee(Long empidL, Employee employee) {
        return employeeRepo.findById(empidL).map(emp ->{
            emp.setName(employee.getName());
            return employeeRepo.save(emp);
        }).orElse(null);
    }

//    @Override
//    public UserDetails loadUserByUsername(String username) {
//        return null;
//    }
//    @Override
//    public UserDetails loadUserByUsername(String username) {
//        Employee employee = employeeRepo.findByUsername(username);
//
//        if (employee == null) {
//            throw new UsernameNotFoundException("User not found: " + username);
//        }
//
//        return org.springframework.security.core.userdetails.User
//                .withUsername(employee.getUsername())
//                .password(employee.getPassword())
//                .authorities("USER")
//                .build();
//    }


}
