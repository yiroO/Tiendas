package com.cloe.courier.repository;

import com.cloe.courier.model.entity.SystemValue;
import com.cloe.courier.model.enums.SystemValueTypes;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SystemValueRepository extends BaseRepository<SystemValue, Long> {
    Optional<SystemValue> findByTypeAndValue(SystemValueTypes type, String value);
}
