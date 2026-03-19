package org.example.mapper;

import org.example.entity.Employee;
import org.example.model.EmployeeDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    Employee toEntity(EmployeeDTO dto);

    EmployeeDTO toDTO(Employee entity);

    @BeanMapping
    void updateEmployeeFromDto(EmployeeDTO dto, @MappingTarget Employee entity);
}
