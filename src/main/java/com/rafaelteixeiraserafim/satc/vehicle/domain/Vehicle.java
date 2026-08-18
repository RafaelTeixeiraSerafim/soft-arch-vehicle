package com.rafaelteixeiraserafim.satc.vehicle.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Getter
    @Setter
    private Integer year;

    @Getter
    @Setter
    private String model;

    protected Vehicle() {}

    public Vehicle(Integer year, String model) {
        this.year = year;
        this.model = model;
    }
}
