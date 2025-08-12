package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.BranchDTO;
import com.cloe.courier.model.entity.Branch;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(uses = { AddressMapper.class, BaseEntityMapper.class })
public interface BranchMapper {

    BranchMapper INSTANCE = Mappers.getMapper(BranchMapper.class);

    BranchDTO toDTO(Branch source);

    Branch toEntity(BranchDTO source);
}
