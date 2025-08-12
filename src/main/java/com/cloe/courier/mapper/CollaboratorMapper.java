package com.cloe.courier.mapper;

import com.cloe.courier.model.dto.CollaboratorDTO;
import com.cloe.courier.model.entity.Collaborator;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Mapper(uses = { AddressMapper.class, BaseEntityMapper.class })
public interface CollaboratorMapper {

    CollaboratorMapper INSTANCE = Mappers.getMapper(CollaboratorMapper.class);

    @Mapping(target = "birthdate", source = "birthdate", qualifiedByName = "localDateToString")
    CollaboratorDTO toDTO(Collaborator collaborator);

    @Mapping(target = "birthdate", source = "birthdate", qualifiedByName = "stringToLocalDate")
    Collaborator toEntity(CollaboratorDTO collaboratorDTO);

    @Named("localDateToString")
    static String localDateToString(LocalDate date) {
        return date != null ? date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : null;
    }

    @Named("stringToLocalDate")
    static LocalDate stringToLocalDate(String dateString) {
        return (dateString != null && !dateString.isEmpty())
                ? LocalDate.parse(dateString, DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                : null;
    }
}
