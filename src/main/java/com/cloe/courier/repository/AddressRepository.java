package com.cloe.courier.repository;

import com.cloe.courier.model.entity.Address;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends BaseRepository<Address, Long> {
}

