package com.cloe.courier.model;

import com.cloe.courier.util.LocalDateTimeAdapter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.nimbusds.jose.shaded.gson.Gson;
import com.nimbusds.jose.shaded.gson.GsonBuilder;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class BaseModel <T> {

    @JsonIgnore
    public BaseResponse isValid() {
        BaseResponse response = new BaseResponse("OK", "", null);
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        Set<ConstraintViolation<T>> violations = validator.validate((T) this);
        List<String> body = new ArrayList<>();
        violations.forEach(error -> body.add(error.getMessage()));

        if (!violations.isEmpty()) {
            response.setTitle("ERROR");
            response.setMessage("Campo(s) invalido(s): " + String.join(", ", body));
        }
        return response;
    }

    @Override
    public String toString() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        try {
            return objectMapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                    .create();
            return gson.toJson(this);

        }
    }

}
