package com.cloe.courier.model.entity;

import com.cloe.courier.model.entity.base.AliveEntity;
import com.cloe.courier.model.enums.SystemValueTypes;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "system_values")
public class SystemValue extends AliveEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private SystemValueTypes type;

    @Column(nullable = false)
    private String value;

    @Column(nullable = false)
    private String showValue;
}
