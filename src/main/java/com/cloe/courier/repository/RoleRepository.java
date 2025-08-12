package com.cloe.courier.repository;

import com.cloe.courier.model.entity.Role;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends BaseRepository<Role, Long> {
    Optional<Role> findByName(String name);

    @Query("SELECT r FROM Role r JOIN r.accesses a WHERE r.name = :name AND a.module = :module")
    Optional<Role> findByNameAndRoleAccessModule(@Param("name") String name, @Param("module") String module);
}
