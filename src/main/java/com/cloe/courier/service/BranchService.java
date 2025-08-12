package com.cloe.courier.service;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.entity.Branch;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface BranchService extends Service {
    Optional<Branch> findById(Long id);
    Optional<Branch> findByCostCenter(String costCenter);
    BaseResponse save(Branch branch);
    CustomPagination findByCustomPagination(CustomPagination pagination);
}
