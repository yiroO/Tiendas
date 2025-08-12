package com.cloe.courier.model.dto;

import com.cloe.courier.model.BaseModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Optional;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomPaginationDTO<T> extends BaseModel {
    private Integer pageNumber;
    private Integer pageSize;
    private String fieldSort;
    private String sortBy;
    private List<FilterDTO> filters;
    private Integer totalPages;
    private Integer totalElements;
    private List<T> list;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FilterDTO extends BaseModel {
        private String field;
        private String operator;
        private String value;
    }

    @JsonIgnore
    public void initializeDefaults() {
        this.pageNumber = Optional.ofNullable(this.pageNumber).orElse(0);
        this.pageSize = Optional.ofNullable(this.pageSize).orElse(25);
        this.fieldSort = Optional.ofNullable(this.fieldSort).orElse("id");
        this.sortBy = Optional.ofNullable(this.sortBy).orElse("asc");
    }
}
