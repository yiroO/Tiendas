package com.cloe.courier.model.entity;

import com.cloe.courier.model.entity.base.AliveEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "postal_codes")
public class PostalCode extends AliveEntity {

    @Column(length = 5, unique = true, nullable = false)
    private String postalCode;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "postal_code_id")
    private List<ZoneSettings> zoneSettings = new ArrayList<>();
}
