package com.cloe.courier.service;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.entity.SystemValue;
import com.cloe.courier.model.enums.SystemValueTypes;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface SystemValueService extends Service {
    CustomPagination findByCustomPagination(CustomPagination pagination);
    Optional<SystemValue> findById(Long id);
    Optional<SystemValue> findByTypeAndValue(SystemValueTypes type, String value);
    BaseResponse save(SystemValue systemValue);
}
