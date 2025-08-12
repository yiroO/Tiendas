package com.cloe.courier.service.imp;

import com.cloe.courier.mapper.MunicipalityMapper;
import com.cloe.courier.mapper.PostalCodeMapper;
import com.cloe.courier.mapper.StateMapper;
import com.cloe.courier.mapper.ZoneSettingsMapper;
import com.cloe.courier.model.BaseResponse;
import com.cloe.courier.model.dto.StateInformationDTO;
import com.cloe.courier.model.entity.Municipality;
import com.cloe.courier.model.entity.PostalCode;
import com.cloe.courier.model.entity.State;
import com.cloe.courier.model.entity.ZoneSettings;
import com.cloe.courier.repository.StateRepository;
import com.cloe.courier.service.StateService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Component
public class StateServiceImp extends BaseServiceImp<State, Long> implements StateService {

    @Autowired
    private StateRepository repository;

    /**
     * @param name
     * @return
     */
    @Override
    @Cacheable("stateByName")
    @Transactional(readOnly = true)
    public Optional<State> findByName(String name) {
        return repository.findByName(name);
    }

    /**
     * @param postalCode
     * @return
     */
    @Override
    @Cacheable("stateByPostalCode")
    @Transactional(readOnly = true)
    public Optional<State> findByPostalCode(String postalCode) {
        return repository.findByPostalCode(postalCode);
    }

    /**
     * @param name
     * @param municipalityName
     * @param courier
     * @return
     */
    @Override
    @Cacheable("stateByNMNLCN")
    @Transactional(readOnly = true)
    public Optional<State> findByNameAndMunicipalityNameLikeAndCouriersName(String name, String municipalityName, String courier) {
        return repository.findByNameAndMunicipalityNameLikeAndCouriersName(name, municipalityName, courier);
    }

    /**
     * @param postalCode
     * @param courier
     * @return
     */
    @Override
    @Cacheable("stateByPCN")
    @Transactional(readOnly = true)
    public Optional<StateInformationDTO> findByPostalCodeAndCourierName(String postalCode, String courier) {
        Optional<Map<String, Object>> optMap = repository.findByPostalCodeAndCourierName(postalCode, courier.toUpperCase());
        if (optMap.isPresent()) {
            Map<String, Object> map = optMap.get();
            return Optional.of(new StateInformationDTO((String) map.get("courier"), ((Long) map.get("zone")).intValue(), (String) map.get("state"), (String) map.get("postalCode"), (String) map.get("municipality")));
        }
        return Optional.empty();
    }

    /**
     * @param names
     * @return
     */
    @Override
    @Cacheable("stateByNames")
    @Transactional(readOnly = true)
    public List<State> findByNameIn(List<String> names) {
        return repository.findByNameIn(names);
    }

    /**
     * @param state
     * @return
     */
    @CachePut
    @Override
    @Transactional
    public BaseResponse save(State state) {
        BaseResponse response = new BaseResponse();
        response.setTitle("ERROR");
        try {
            State saveState = repository.save(state);
            response.setTitle("OK");
            response.setData(saveState);
        } catch (Exception e) {
            log.info("[StateServiceImp] save (Exception): {}", e.getMessage());
            response.setMessage(e.getMessage());
        }
        return response;
    }

    /**
     * @param states
     * @return
     */
    @CachePut
    @Override
    @Transactional
    public BaseResponse saveAll(List<State> states) {
        BaseResponse response = new BaseResponse();
        response.setTitle("ERROR");
        try {
            List<State> list = repository.saveAll(states);
            response.setTitle("OK");
            response.setData(list);
        } catch (Exception e) {
            log.info("[StateServiceImp] saveAll (Exception): {}", e.getMessage());
            response.setMessage(e.getMessage());
        }
        return response;
    }

    /**
     * @param list
     * @return
     */
    @Override
    public List<State> processByStateInformationDTOs(List<StateInformationDTO> list, List<State> states) {
        list.forEach(info -> {
            if (states.stream().map(State::getName).anyMatch(name -> name.equals(info.getState()))) {
                states.stream().filter(state -> state.getName().equals(info.getState())).forEach(state -> {
                    if (state.getMunicipalities().stream().map(Municipality::getName).anyMatch(name -> name.equals(info.getMunicipality()))) {
                        state.getMunicipalities().stream().filter(municipality -> municipality.getName().equals(info.getMunicipality())).forEach(municipality -> {
                            if (municipality.getPostalCodes().stream().map(PostalCode::getPostalCode).anyMatch(postalCode -> postalCode.equals(info.getPostalCode()))) {
                                municipality.getPostalCodes().stream().filter(postalCode -> postalCode.getPostalCode().equals(info.getPostalCode())).forEach(postalCode -> {
                                    if (postalCode.getZoneSettings().stream().map(ZoneSettings::getCourier).noneMatch(courier -> courier.equals(info.getCourier().toUpperCase()))) {
                                        postalCode.getZoneSettings().add(ZoneSettingsMapper.INSTANCE.getToStateInformationDTO(info));
                                    }
                                });
                            } else {
                                municipality.getPostalCodes().add(PostalCodeMapper.INSTANCE.getToStateInformationDTO(info));
                            }
                        });
                    } else {
                        state.getMunicipalities().add(MunicipalityMapper.INSTANCE.getToStateInformationDTO(info));
                    }
                });
            } else {
                states.add(StateMapper.INSTANCE.getToStateInformationDTO(info));
            }
        });
        return states;
    }
}