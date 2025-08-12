package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.StateInformationDTO;
import com.cloe.courier.model.entity.Municipality;
import com.cloe.courier.model.entity.State;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;

@Mapper(uses = BaseEntityMapper.class)
public interface StateMapper {

    StateMapper INSTANCE = Mappers.getMapper(StateMapper.class);

    @Mapping(target = "name", source = "state")
    @Mapping(target = "municipalities", expression = "java(StateMapper.extractMunicipalities(source))")
    State getToStateInformationDTO(StateInformationDTO source);

    @Named("extractMunicipalities")
    static List<Municipality> extractMunicipalities(StateInformationDTO dto) {
        List<Municipality> list = new ArrayList<>();
        list.add(MunicipalityMapper.INSTANCE.getToStateInformationDTO(dto));
        return list;
    }
}
