package com.cloe.courier.model.entity;

import com.cloe.courier.model.entity.base.AliveEntity;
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
@Table(name = "branches")
public class Branch extends AliveEntity {

    @Column(length = 50, nullable = false, unique = true)
    private String costCenter;

    @Column(length = 50, nullable = false)
    private String manager;


    @Column(nullable = false)
    private String attention;
    private String recipient;

    @Column(length = 25)
    private String phoneNumber;
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;
}
