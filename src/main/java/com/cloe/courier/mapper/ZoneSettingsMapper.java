package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.StateInformationDTO;
import com.cloe.courier.model.entity.ZoneSettings;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ZoneSettingsMapper {

    ZoneSettingsMapper INSTANCE = Mappers.getMapper(ZoneSettingsMapper.class);

    @Mapping(target = "zone", source = "zone", qualifiedByName = "extractLong")
    @Mapping(target = "courier", source = "courier", qualifiedByName = "toUpperCase")
    ZoneSettings getToStateInformationDTO(StateInformationDTO source);

    @Named("toUpperCase")
    static String toUpperCase(String courier) {
        return courier.toUpperCase();
    }

    @Named("extractLong")
    static long extractLong(int zone) {
        return (long) zone;
    }
}
