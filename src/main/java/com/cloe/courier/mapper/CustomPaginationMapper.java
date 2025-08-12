package com.cloe.courier.mapper;

import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.CustomPaginationDTO;
import com.cloe.courier.model.enums.FilterOperators;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;

@Mapper
public interface CustomPaginationMapper {

    CustomPaginationMapper INSTANCE = Mappers.getMapper(CustomPaginationMapper.class);

    @Mapping(target = "filters", source = "filters", qualifiedByName = "toFilterDTOList")
    CustomPaginationDTO toDTO(CustomPagination customPagination);

    @Mapping(target = "filters", source = "filters", qualifiedByName = "toFilterList")
    CustomPagination toEntity(CustomPaginationDTO customPaginationDTO);

    @Mapping(source = "operator", target = "operator", qualifiedByName = "mapFilterOperatorToString")
    CustomPaginationDTO.FilterDTO toFilterDTO(CustomPagination.Filter filter);

    @Mapping(source = "operator", target = "operator", qualifiedByName = "mapStringToFilterOperator")
    CustomPagination.Filter toFilter(CustomPaginationDTO.FilterDTO filterDTO);

    @Named("toFilterDTOList")
    static List<CustomPaginationDTO.FilterDTO> toFilterDTOList(List<CustomPagination.Filter> filters) {
        return filters.stream()
               .map(CustomPaginationMapper.INSTANCE::toFilterDTO)
                .toList();
    }

    @Named("toFilterList")
    static List<CustomPagination.Filter> toFilterList(List<CustomPaginationDTO.FilterDTO> filters) {
        return !filters.isEmpty() ? filters.stream()
               .map(CustomPaginationMapper.INSTANCE::toFilter)
                .toList() : new ArrayList<>();
    }

    @Named("mapFilterOperatorToString")
    static String mapFilterOperatorToString(FilterOperators operator) {
        if (operator == null) {
            return null;
        }
        return FilterOperators.fromEnum(operator);
    }

    @Named("mapStringToFilterOperator")
    static FilterOperators mapStringToFilterOperator(String operator) {
        if (operator == null) {
            return null;
        }
        return FilterOperators.fromString(operator);
    }
}
