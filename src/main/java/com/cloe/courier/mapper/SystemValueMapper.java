package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.SystemValueDTO;
import com.cloe.courier.model.entity.SystemValue;
import com.cloe.courier.model.enums.SystemValueTypes;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper(uses = BaseEntityMapper.class)
public interface SystemValueMapper {

    SystemValueMapper INSTANCE = Mappers.getMapper(SystemValueMapper.class);

    @Mapping(target = "type", source = "type", qualifiedByName = "enumToString")
    @Mapping(target = "createdDate", source = "createdDate", qualifiedByName = "localDateTimeToString")
    @Mapping(target = "lastModifiedDate", source = "lastModifiedDate", qualifiedByName = "localDateTimeToString")
    SystemValueDTO toDTO(SystemValue source);

    @Mapping(target = "type", source = "type", qualifiedByName = "stringToEnum")
    @Mapping(target = "createdDate", source = "createdDate", qualifiedByName = "stringToLocalDateTime")
    @Mapping(target = "lastModifiedDate", source = "lastModifiedDate", qualifiedByName = "stringToLocalDateTime")
    SystemValue toEntity(SystemValueDTO source);

    @Named("stringToEnum")
    static SystemValueTypes stringToEnum(String type) {
        return SystemValueTypes.findByString(type);
    }

    @Named("enumToString")
    static String enumToString(SystemValueTypes type) {
        return type != null ? type.name() : null;
    }
}
