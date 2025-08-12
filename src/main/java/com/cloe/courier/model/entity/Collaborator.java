package com.cloe.courier.model.entity;

import com.cloe.courier.model.entity.base.AliveEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "collaborators")
public class Collaborator extends AliveEntity {

    @Column(length = 150, nullable = false)
    private String name;

    @Column(length = 150, nullable = false)
    private String firstSurname;

    @Column(length = 150)
    private String secondSurname;
    private LocalDate birthdate;

    @Column(length = 25, unique = true)
    private String phoneNumber;

    @Column(unique = true)
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;
}
