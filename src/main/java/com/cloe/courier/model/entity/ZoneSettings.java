package com.cloe.courier.model.entity;

import com.cloe.courier.model.entity.base.AliveEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "zone_settings", uniqueConstraints = { @UniqueConstraint(columnNames = {"courier", "postal_code_id"})})
public class ZoneSettings extends AliveEntity {

    @Column(length = 25, nullable = false)
    private String courier;

    @Column(nullable = false)
    private Long zone;
}
