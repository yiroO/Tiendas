package com.cloe.courier.repository;

import com.cloe.courier.model.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends BaseRepository<User, Long> {
    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    @Query("SELECT u FROM User u JOIN u.collaborator c WHERE c.id = :collaboratorId")
    Optional<User> findByCollaboratorId(@Param("collaboratorId") Long collaboratorId);
}
