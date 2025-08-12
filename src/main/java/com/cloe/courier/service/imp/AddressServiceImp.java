package com.cloe.courier.service.imp;

import com.cloe.courier.mapper.AddressMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.AddressDTO;
import com.cloe.courier.model.entity.Address;
import com.cloe.courier.service.AddressService;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class AddressServiceImp extends BaseServiceImp<Address, Long> implements AddressService {


    /**
     * @param address
     * @return
     */
    @CachePut
    @Override
    @Transactional
    public BaseResponse<AddressDTO> save(Address address) {
        return super.save(address, AddressMapper.INSTANCE::toDTO);
    }

    /**
     * @param pagination
     * @return
     */
    @Override
    @Cacheable("address")
    @Transactional(readOnly = true)
    public CustomPagination findByCustomPagination(CustomPagination pagination) {
        return super.findByCustomPagination(pagination, AddressMapper.INSTANCE::toDTO);
    }
}