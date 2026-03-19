package org.example.mapper;

import org.example.entity.Address;
import org.example.model.AddressDTO;
import org.mapstruct.Mapper;

@Mapper
public interface AddressMapper {

    Address toEntity(AddressDTO dto);
    AddressDTO toDTO(Address entity);
}
