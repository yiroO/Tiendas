package com.cloe.courier.service;

import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.dto.StateInformationDTO;
import com.cloe.courier.model.entity.State;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface StateService extends Service {
    Optional<State> findByName(String name);
    Optional<State> findByPostalCode(String postalCode);
    Optional<State> findByNameAndMunicipalityNameLikeAndCouriersName(String name, String municipalityName, String courier);
    Optional<StateInformationDTO> findByPostalCodeAndCourierName(String postalCode, String courier);
    List<State> findByNameIn(List<String> names);
    BaseResponse save(State state);
    BaseResponse saveAll(List<State> states);
    List<State> processByStateInformationDTOs(List<StateInformationDTO> list, List<State> states);
}
