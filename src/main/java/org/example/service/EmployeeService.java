package org.example.service;

import org.example.entity.Address;
import org.example.entity.Employee;
import org.example.mapper.EmployeeMapper;
import org.example.model.EmployeeDTO;
import org.example.repository.AddressRespository;
import org.example.repository.EmployeeRespository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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
    @Transactional
    public EmployeeDTO saveEmployee(EmployeeDTO dto) {
        Employee employee = employeeMapper.toEntity(dto);
        employee.setId(generateNewEmployeeId());
        Employee savedEmployee = employeeRespository.save(employee);
        return employeeMapper.toDTO(savedEmployee);
    }

    private String generateNewEmployeeId() {
        long count = employeeRespository.count() + 1;
        return String.format("E%05d", count); // E00001, E00002, etc.
    }

//Update Employee

    public EmployeeDTO updateEmployee(String id, EmployeeDTO dto) {


        Employee employee = employeeRespository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        employeeMapper.updateEmployeeFromDto(dto, employee);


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

    // patch update
    public  EmployeeDTO updateActiveStatus(String id, Boolean active){

        Employee employee = employeeRespository.findById(id).orElseThrow(()  -> new RuntimeException("Employee not found"));

        employee.setActive(active);

        Employee updatedEmployee = employeeRespository.save(employee);

        return  employeeMapper.toDTO(updatedEmployee);
    }

    //Bonus Update
    @Transactional
    public List<EmployeeDTO> applyBouns(String role){

        List<Employee> employees;

        if(role != null && !role.isEmpty()){

            employees = employeeRespository.findByRole(role);
        } else {

            employees = employeeRespository.findAll();
        }

        for(Employee e : employees){

            double bounsPercentage = "SCRUM_MASTER".equalsIgnoreCase(e.getRole()) ? 5 : 10;
            e.setSalary(e.getSalary() + (e.getSalary() *bounsPercentage/100));
        }

        List<Employee> updateEmployees = employeeRespository.saveAll(employees);
        return updateEmployees.stream().map(employeeMapper::toDTO).toList();
    }


}

