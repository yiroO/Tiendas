package com.cloe.courier.model;

import com.cloe.courier.model.enums.FilterOperators;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.criteria.Path;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Getter
@Setter
public class CustomPagination<T, D> extends BaseModel {
    private Integer pageNumber;
    private Integer pageSize;
    private String fieldSort;
    private String sortBy;
    private List<Filter> filters;
    private Integer totalPages;
    private Integer totalElements;
    private List<D> list;

    @JsonIgnore
    public Pageable getPageable() {
        return PageRequest.of(this.getPageNumber(), this.getPageSize()).withSort(this.getSort());
    }

    @JsonIgnore
    public Sort getSort() {
        Sort.Direction direction = "desc".equalsIgnoreCase(this.sortBy) ? Sort.Direction.DESC : Sort.Direction.ASC;
        return Sort.by(direction, this.fieldSort);
    }

    @JsonIgnore
    public <T> Specification<T> getSpecification(Class<T> entity) {
        Specification<T> specification = Specification.allOf();
        for (Filter filter : this.filters) {
            if (StringUtils.isNotBlank(filter.getField()) && StringUtils.isNotBlank(filter.getValue()) && filter.getOperator() != null) {
                specification = applyFilter(specification, filter);
            }
        }
        return specification;
    }

    @JsonIgnore
    private <T> Specification<T> applyFilter(Specification<T> spec, Filter filter) {
        String field = filter.getField();
        String value = filter.getValue();
        FilterOperators operator = filter.getOperator();

        if (StringUtils.isBlank(field) || operator == null) return spec;

        return spec.and((root, query, cb) -> {
            Path<?> path = root.get(field);

            switch (operator) {
                case EQUALS:
                    return cb.equal(path, convert(path, value));
                case NOT_EQUALS:
                    return cb.notEqual(path, convert(path, value));
                case CONTAINS:
                    return cb.like(cb.lower(path.as(String.class)), "%" + value.toLowerCase() + "%");
                case START_WITH:
                    return cb.like(cb.lower(path.as(String.class)), value.toLowerCase() + "%");
                case END_WITH:
                    return cb.like(cb.lower(path.as(String.class)), "%" + value.toLowerCase());
                case GT:
                    return cb.greaterThan(path.as(String.class), value);
                case GTE:
                    return cb.greaterThanOrEqualTo(path.as(String.class), value);
                case LT:
                    return cb.lessThan(path.as(String.class), value);
                case LTE:
                    return cb.lessThanOrEqualTo(path.as(String.class), value);
                case IS_NULL:
                    return cb.isNull(path);
                case IS_NOT_NULL:
                    return cb.isNotNull(path);
                case IS_FALSE:
                    return cb.isFalse(path.as(Boolean.class));
                case IS_TRUE:
                    return cb.isTrue(path.as(Boolean.class));
                case IS_ANY_OF:
                    List<String> values = Arrays.stream(value.replaceAll("[\\[\\]]", "").split(",")).map(String::trim).toList();
                    return path.in(values);
                default:
                    return cb.conjunction();
            }
        });
    }

    @JsonIgnore
    private Object convert(Path<?> path, String value) {
        Class<?> type = path.getJavaType();
        if (type.equals(String.class)) return value;
        if (type.equals(Boolean.class)) return Boolean.valueOf(value);
        if (type.equals(Integer.class)) return Integer.valueOf(value);
        if (type.equals(Long.class)) return Long.valueOf(value);
        if (type.equals(Double.class)) return Double.valueOf(value);
        // Agrega otros tipos según necesites
        return value; // fallback
    }

    @JsonIgnore
    public CustomPagination<T, D> getByPage(Page<T> page, List<D> list) {
        this.pageNumber = page.getNumber();
        this.pageSize = page.getSize();
        this.totalPages = page.getTotalPages();
        this.totalElements = Math.toIntExact(page.getTotalElements());
        this.list = list;
        return this;
    }

    @Getter
    @Setter
    public static class Filter extends BaseModel {
        private String field;
        private FilterOperators operator;
        private String value;
    }

}