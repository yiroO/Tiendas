package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.BranchDTO;
import com.cloe.courier.model.dto.RoleDTO;
import com.cloe.courier.model.dto.UserDTO;
import com.cloe.courier.model.entity.Branch;
import com.cloe.courier.model.entity.Role;
import com.cloe.courier.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(uses = { CollaboratorMapper.class, AddressMapper.class, BaseEntityMapper.class })
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "roles", source = "roles", qualifiedByName = "extractRolesDTOByEntities")
    @Mapping(target = "branches", source = "branches", qualifiedByName = "extractBranchesDTOByEntities")
    UserDTO toDTO(User user);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "branches", ignore = true)
    @Mapping(target = "email", source = "email")
    @Mapping(target = "username", source = "username")
    @Mapping(target = "superUser", source = "superUser")
    @Mapping(target = "collaborator", source = "collaborator")
    User toEntity(UserDTO userDTO);

    @Named("extractRolesDTOByEntities")
    static List<RoleDTO> extractRolesDTOByEntities(List<Role> roles) {
        return roles != null ? roles.stream().map(RoleMapper.INSTANCE::toDTO).toList() : null;
    }

    @Named("extractBranchesDTOByEntities")
    static List<BranchDTO> extractBranchesDTOByEntities(List<Branch> branches) {
        return branches != null ? branches.stream().map(BranchMapper.INSTANCE::toDTO).toList() : null;
    }
}
