package com.cloe.courier.model.dto;

import com.cloe.courier.model.BaseModel;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public class BaseDTO extends BaseModel {
    private boolean alive;
    private String createdBy;
    private String createdDate;
    private String lastModifiedBy;
    private String lastModifiedDate;
}
