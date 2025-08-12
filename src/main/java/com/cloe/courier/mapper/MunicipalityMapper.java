package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.StateInformationDTO;
import com.cloe.courier.model.entity.Municipality;
import com.cloe.courier.model.entity.PostalCode;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;

@Mapper
public interface MunicipalityMapper {

    MunicipalityMapper INSTANCE = Mappers.getMapper(MunicipalityMapper.class);

    @Mapping(target = "name", source = "municipality")
    @Mapping(target = "postalCodes", expression = "java(MunicipalityMapper.extractPostalCodes(source))")
    Municipality getToStateInformationDTO(StateInformationDTO source);

    @Named("extractPostalCodes")
    static List<PostalCode> extractPostalCodes(StateInformationDTO dto) {
        List<PostalCode> list = new ArrayList<>();
        list.add(PostalCodeMapper.INSTANCE.getToStateInformationDTO(dto));
        return list;
    }
}
