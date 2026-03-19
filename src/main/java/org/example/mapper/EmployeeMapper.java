package org.example.mapper;

import org.example.entity.Employee;
import org.example.model.EmployeeDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    Employee toEntity(EmployeeDTO dto);

    EmployeeDTO toDTO(Employee entity);
}
