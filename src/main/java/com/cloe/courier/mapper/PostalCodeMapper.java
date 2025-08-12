package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.StateInformationDTO;
import com.cloe.courier.model.entity.PostalCode;
import com.cloe.courier.model.entity.ZoneSettings;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;

@Mapper
public interface PostalCodeMapper {

    PostalCodeMapper INSTANCE = Mappers.getMapper(PostalCodeMapper.class);

    @Mapping(target = "postalCode", source = "postalCode")
    @Mapping(target = "zoneSettings", expression = "java(PostalCodeMapper.extractZoneSettings(source))")
    PostalCode getToStateInformationDTO(StateInformationDTO source);

    @Named("extractZoneSettings")
    static List<ZoneSettings> extractZoneSettings(StateInformationDTO dto) {
        List<ZoneSettings> list = new ArrayList<>();
        list.add(ZoneSettingsMapper.INSTANCE.getToStateInformationDTO(dto));
        return list;
    }
}
