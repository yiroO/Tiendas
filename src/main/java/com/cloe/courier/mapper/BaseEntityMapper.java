package com.cloe.courier.mapper;

import org.apache.commons.lang3.StringUtils;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Mapper
public interface BaseEntityMapper {

    BaseEntityMapper INSTANCE = Mappers.getMapper(BaseEntityMapper.class);

    @Named("stringToLocalDateTime")
    public static LocalDateTime stringToLocalDateTime(String dateString) {
        return StringUtils.isNoneBlank(dateString) ? LocalDateTime.parse(dateString, DateTimeFormatter.ISO_DATE_TIME) : null;
    }

    @Named("localDateTimeToString")
    public static String localDateTimeToString(LocalDateTime localDateTime) {
        return localDateTime != null ? localDateTime.format(DateTimeFormatter.ISO_DATE_TIME) : null;
    }
}
