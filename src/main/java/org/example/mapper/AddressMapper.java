package org.example.mapper;

import org.example.entity.Address;
import org.example.model.AddressDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper
public interface AddressMapper {

    Address toEntity(AddressDTO dto);
    AddressDTO toDTO(Address entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateAddressFromDto(AddressDTO dto, @MappingTarget Address address);

}
