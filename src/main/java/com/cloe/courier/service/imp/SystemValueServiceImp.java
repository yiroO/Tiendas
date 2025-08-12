package com.cloe.courier.service.imp;

import com.cloe.courier.mapper.SystemValueMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.entity.SystemValue;
import com.cloe.courier.model.enums.SystemValueTypes;
import com.cloe.courier.repository.SystemValueRepository;
import com.cloe.courier.service.SystemValueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
public class SystemValueServiceImp extends BaseServiceImp<SystemValue, Long> implements SystemValueService {

    @Autowired
    private SystemValueRepository repository;

    /**
     * @param systemValue
     * @return
     */
    @CachePut
    @Override
    @Transactional
    public BaseResponse save(SystemValue systemValue) {
        return super.save(systemValue, SystemValueMapper.INSTANCE::toDTO);
    }

    /**
     * @param pagination
     * @return
     */
    @Override
    @Cacheable("systemValues")
    @Transactional(readOnly = true)
    public CustomPagination findByCustomPagination(CustomPagination pagination) {
        return super.findByCustomPagination(pagination, SystemValueMapper.INSTANCE::toDTO);
    }

    /**
     * @param type
     * @param value
     * @return
     */
    @Override
    @Cacheable("systemValueByTypeAndValue")
    @Transactional(readOnly = true)
    public Optional<SystemValue> findByTypeAndValue(SystemValueTypes type, String value) {
        return repository.findByTypeAndValue(type, value);
    }
}
