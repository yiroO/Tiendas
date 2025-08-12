package com.cloe.courier.model.dto;

import com.cloe.courier.model.BaseModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StateInformationDTO extends BaseModel {
    private String courier;
    private int zone;
    private String state;
    private String postalCode;
    private String municipality;

    public void setPostalCode(String postalCode) {
        this.postalCode = Integer.parseInt(postalCode) < 10000 ? "0" + postalCode : postalCode;
    }
}
