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
@Table(name= "states")
public class State extends AliveEntity {

    @Column(length = 50, unique = true, nullable = false)
    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "state_id")
    private List<Municipality> municipalities = new ArrayList<>();
}
