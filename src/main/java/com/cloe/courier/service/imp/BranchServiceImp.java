package com.cloe.courier.service.imp;

import com.cloe.courier.mapper.BranchMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.CustomPagination;
import com.cloe.courier.model.dto.BranchDTO;
import com.cloe.courier.model.entity.Branch;
import com.cloe.courier.repository.BranchRepository;
import com.cloe.courier.service.BranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
public class BranchServiceImp extends BaseServiceImp<Branch, Long> implements BranchService {

    @Autowired
    private BranchRepository repository;

    /**
     * @param costCenter
     * @return
     */
    @Override
    @Cacheable("branchByCostCenter")
    @Transactional(readOnly = true)
    public Optional<Branch> findByCostCenter(String costCenter) {
        return repository.findByCostCenter(costCenter);
    }

    /**
     * @param branch
     * @return
     */
    @CachePut
    @Override
    @Transactional
    public BaseResponse<BranchDTO> save(Branch branch) {
        return super.save(branch, BranchMapper.INSTANCE::toDTO);
    }

    /**
     * @param pagination
     * @return
     */
    @Override
    @Cacheable("branches")
    @Transactional(readOnly = true)
    public CustomPagination findByCustomPagination(CustomPagination pagination) {
        return super.findByCustomPagination(pagination, BranchMapper.INSTANCE::toDTO);
    }
}