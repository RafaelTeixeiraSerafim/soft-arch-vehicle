package com.rafaelteixeiraserafim.satc.vehicle.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VehicleRepository {
    Vehicle save(Vehicle order);
    Optional<Vehicle> findById(UUID id);
    List<Vehicle> findAll();
    void deleteById(UUID id);
}
