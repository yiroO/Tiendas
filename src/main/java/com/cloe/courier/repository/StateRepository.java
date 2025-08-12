package com.cloe.courier.repository;

import com.cloe.courier.model.entity.State;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface StateRepository extends BaseRepository<State, Long> {
    Optional<State> findByName(String name);

    List<State> findByNameIn(List<String> names);

    @Query("SELECT s FROM State s JOIN s.municipalities m JOIN m.postalCodes pc WHERE pc.postalCode =:postalCode")
    Optional<State> findByPostalCode(@Param("postalCode") String postalCode);

    @Query("SELECT s FROM State s JOIN s.municipalities m JOIN m.postalCodes pc JOIN zoneSettings zs " +
            "WHERE s.name =:name AND m.name LIKE %:municipalityName% AND zs.courier LIKE %:courier%")
    Optional<State> findByNameAndMunicipalityNameLikeAndCouriersName(String name, String municipalityName, String courier);

    @Query("SELECT zs.courier AS courier, zs.zone AS zone, s.name AS state, pc.postalCode AS postalCode, m.name AS municipality " +
            "FROM State s JOIN s.municipalities m JOIN m.postalCodes pc JOIN zoneSettings zs " +
            "WHERE pc.postalCode = :postalCode AND zs.courier =:courier")
    Optional<Map<String, Object>> findByPostalCodeAndCourierName(String postalCode, String courier);
}
