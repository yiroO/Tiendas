package com.cloe.courier.service.imp;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.repository.BaseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.util.Optional;
import java.util.function.Function;

@Slf4j
public abstract class BaseServiceImp<T, ID extends Serializable> {

    @Autowired
    protected BaseRepository<T, ID> repository;

    private final Class<T> entityClass;

    @SuppressWarnings("unchecked")
    public BaseServiceImp() {
        this.entityClass = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * @param id
     * @return
     */
    @Transactional(readOnly = true)
    public Optional<T> findById(ID id) {
        return repository.findById(id);
    }

    public <D> BaseResponse<D> save(T entity, Function<T, D> mapper) {
        BaseResponse<D> response = new BaseResponse<>();
        response.setTitle("ERROR");
        try {
            T saved = repository.save(entity);
            response.setTitle("OK");
            response.setData(mapper.apply(saved));
        } catch (Exception ex) {
            log.error("[{}] save (Exception): {}", entityClass.getSimpleName(), ex.getMessage());
            response.setMessage(ex.getMessage());
        }
        return response;
    }

    public <D> CustomPagination findByCustomPagination(CustomPagination pagination, Function<T, D> mapper) {
        Specification<T> specification = pagination.getSpecification(entityClass);
        Pageable pageable = pagination.getPageable();
        Page<T> page = repository.findAll(specification, pageable);
        pagination.getByPage(page, page.getContent().stream().map(mapper).toList());
        return pagination;
    }

    /**
     * @return
     */
    public String value() {
        return "";
    }

    /**
     * Returns the annotation interface of this annotation.
     *
     * @return the annotation interface of this annotation
     * @apiNote Implementation-dependent classes are used to provide
     * the implementations of annotations. Therefore, calling {@link
     * Object#getClass getClass} on an annotation will return an
     * implementation-dependent class. In contrast, this method will
     * reliably return the annotation interface of the annotation.
     * @see Enum#getDeclaringClass
     */
    public Class<? extends Annotation> annotationType() {
        return null;
    }
}
