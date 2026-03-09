package org.example.service;

import org.example.entity.Employee;
import org.example.repository.EmployeeRespository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private EmployeeRespository employeeRespository;

    public  EmployeeService(EmployeeRespository employeeRespository){
        this.employeeRespository= employeeRespository;
    }

    //Save Employee

    public Employee saveEmployee(Employee employee){
        return employeeRespository.save(employee);
    }

    //Get Employee by ID

    public Optional<Employee> getEmployeeById(String id){
        return employeeRespository.findById(id);
    }

    //Get all employees

    public List<Employee> getAllEmployees(){
        return employeeRespository.findAll();
    }

    //Update Employee

    public Employee updateEmployee(String id, Employee employee){

        employee.setId(id);
        return employeeRespository.save(employee);
    }

    //Delete Employee

    public void deleteEmployee(String id){

        employeeRespository.deleteById(id);

    }
}
