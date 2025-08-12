package com.cloe.courier.repository;

import com.cloe.courier.model.entity.Branch;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BranchRepository extends BaseRepository<Branch, Long> {
    Optional<Branch> findByCostCenter(String costCenter);
}
