package com.cloe.courier.model.entity;

import com.cloe.courier.model.entity.base.AliveEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "address")
public class Address extends AliveEntity {

    @Column(nullable = false)
    private String street;

    @Column(length = 20, nullable = false)
    private String exteriorNumber;

    @Column(length = 20)
    private String interiorNumber;

    @Column(nullable = false)
    private String colony;

    @Column(length = 50, nullable = false)
    private String municipalityOrDelegation;

    @Column(length = 50, nullable = false)
    private String city;

    @Column(length = 50, nullable = false)
    private String state;

    @Column(length = 10, nullable = false)
    private String country;

    @Column(length = 5, nullable = false)
    private String zipCode;

    private String reference;
}
