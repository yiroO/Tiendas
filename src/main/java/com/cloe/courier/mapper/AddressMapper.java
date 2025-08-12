package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.AddressDTO;
import com.cloe.courier.model.entity.Address;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(uses = BaseEntityMapper.class)
public interface AddressMapper {

    AddressMapper INSTANCE = Mappers.getMapper(AddressMapper.class);

    AddressDTO toDTO(Address source);

    Address toEntity(AddressDTO source);
}
