package org.example.controller;

import org.example.model.EmployeeDTO;
import org.example.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //POST create employee

    @PostMapping
    public EmployeeDTO createEmployee(@RequestBody EmployeeDTO dto) {
        return employeeService.saveEmployee(dto);
    }

    //Get Employee by ID

    @GetMapping("/{id}")
    public EmployeeDTO getEmployee(@PathVariable String id) {
        return employeeService.getEmployee(id);
    }

    //PUT --Update Employee
    @PutMapping("{id}")
    public EmployeeDTO updateEmployee(@PathVariable String id, @RequestBody EmployeeDTO dto) {
        return employeeService.updateEmployee(id, dto);
    }

    //DELETE - delete employee
    @DeleteMapping("{id}")
    public void deleteEmployee(@PathVariable String id) {
        employeeService.deleteEmployee(id);
    }

    //Patch
    @PatchMapping("/{id}/active")
    public EmployeeDTO updateActiveStatus(@PathVariable String id, @RequestParam Boolean active){

        return employeeService.updateActiveStatus(id, active);
    }

    //Patch Bonus Update
    @PatchMapping("/bonus")
    public List<EmployeeDTO> updateBonus(@RequestParam(required = false) String role){

        return employeeService.applyBouns(role);
    }
}
