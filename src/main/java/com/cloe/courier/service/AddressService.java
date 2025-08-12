package com.cloe.courier.service;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.entity.Address;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface AddressService extends Service {
    Optional<Address> findById(Long id);
    BaseResponse save(Address address);
    CustomPagination findByCustomPagination(CustomPagination pagination);
}
