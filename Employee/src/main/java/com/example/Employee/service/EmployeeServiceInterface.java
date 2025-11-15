package com.example.Employee.service;


import com.example.Employee.entity.Employee;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmployeeServiceInterface {


    Employee saveEmployee(Employee employee);

    List<Employee> getAllEmployee();

    Employee getEmpById(Long empidL);

    void deleteById(Long empidL);

    void deleteAll();

    Employee updateEmployee(Long empidL, Employee employee);

    UserDetails loadUserByUsername(String username);
}


