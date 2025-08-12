package com.cloe.courier.repository;

import com.cloe.courier.model.entity.Collaborator;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CollaboratorRepository extends BaseRepository<Collaborator, Long> {
    Optional<Collaborator> findByEmail(String email);

    Optional<Collaborator> findByPhoneNumber(String phoneNumber);
}
