package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.RoleDTO;
import com.cloe.courier.model.entity.Role;
import com.cloe.courier.model.entity.RoleAccess;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Mapper(uses = BaseEntityMapper.class)
public interface RoleMapper {

    RoleMapper INSTANCE = Mappers.getMapper(RoleMapper.class);

    @Mapping(target = "accesses", source = "accesses", qualifiedByName = "accessToAccessDto")
    @Mapping(target = "createdDate", source = "createdDate", qualifiedByName = "localDateTimeToString")
    @Mapping(target = "lastModifiedDate", source = "lastModifiedDate", qualifiedByName = "localDateTimeToString")
    RoleDTO toDTO(Role source);

    @Mapping(target = "accesses", source = "accesses", qualifiedByName = "accessDtoToAccess")
    @Mapping(target = "createdDate", source = "createdDate", qualifiedByName = "stringToLocalDateTime")
    @Mapping(target = "lastModifiedDate", source = "lastModifiedDate", qualifiedByName = "stringToLocalDateTime")
    Role toEntity(RoleDTO source);

    @Mapping(target = "permissions", source = "permissions", qualifiedByName = "extractPermissionsList")
    RoleDTO.RoleAccessDTO toRoleAccessDTO(RoleAccess source);

    @Mapping(target = "permissions", source = "permissions", qualifiedByName = "extractPermissionsString")
    RoleAccess toRoleAccessEntity(RoleDTO.RoleAccessDTO source);

    @Named("accessToAccessDto")
    static List<RoleDTO.RoleAccessDTO> accessToAccessDto(List<RoleAccess> list) {
        return !list.isEmpty() ? list.stream()
                .map(RoleMapper.INSTANCE::toRoleAccessDTO).toList() :
                new ArrayList<>();
    }

    @Named("accessDtoToAccess")
    static List<RoleAccess> accessDtoToAccess(List<RoleDTO.RoleAccessDTO> list) {
        return !list.isEmpty() ? list.stream()
                .map(RoleMapper.INSTANCE::toRoleAccessEntity).toList() :
                new ArrayList<>();
    }

    @Named("extractPermissionsList")
    static List<String> extractPermissionsList(String permissions) {
        return Arrays.asList(permissions.split(","));
    }

    @Named("extractPermissionsString")
    static String extractPermissionsString(List<String> permissions) {
        return String.join(",", permissions);
    }
}
