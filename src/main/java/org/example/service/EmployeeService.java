package org.example.service;

import org.example.entity.Address;
import org.example.entity.Employee;
import org.example.mapper.EmployeeMapper;
import org.example.model.EmployeeDTO;
import org.example.repository.AddressRespository;
import org.example.repository.EmployeeRespository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private EmployeeRespository employeeRespository;
    private EmployeeMapper employeeMapper;
    private AddressRespository addressRepository;

    public EmployeeService(EmployeeRespository employeeRespository, EmployeeMapper employeeMapper, AddressRespository addressRepository) {
        this.employeeRespository = employeeRespository;
        this.employeeMapper = employeeMapper;
        this.addressRepository = addressRepository;
    }

    //Save Employee
    public EmployeeDTO saveEmployee(EmployeeDTO dto) {
        Employee employee = employeeMapper.toEntity(dto);

        Address savedAddress = addressRepository.save(employee.getAddress());
        employee.setAddress(savedAddress);
        Employee savedEmployee = employeeRespository.save(employee);
        return employeeMapper.toDTO(savedEmployee);
    }

//Update Employee

    public EmployeeDTO updateEmployee(String id, EmployeeDTO dto) {

        Employee employee = employeeRespository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        employee.setName(dto.getName());
        employee.setDoj(dto.getDoj());
        employee.setAge(dto.getAge());
        employee.setRole(dto.getRole());
        employee.setSalary(dto.getSalary());
        employee.setMarried(dto.isMarried());
        employee.setAddress(employeeMapper.toEntity(dto).getAddress());
        Employee updatedEmployee = employeeRespository.save(employee);

        return employeeMapper.toDTO(updatedEmployee);
    }


//Get Employee

    public EmployeeDTO getEmployee(String id) {

        Employee employee = employeeRespository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));

        return employeeMapper.toDTO(employee);
    }

    //Delete Employee

    public void deleteEmployee(String id) {

        Employee employee = employeeRespository.findById(id).orElseThrow(() -> new RuntimeException("Employe not found"));
        addressRepository.delete(employee.getAddress());
        employeeRespository.delete(employee);
    }


}

