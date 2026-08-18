package com.rafaelteixeiraserafim.satc.vehicle.persistence;

import com.rafaelteixeiraserafim.satc.vehicle.domain.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VehicleJpaRepository extends JpaRepository<Vehicle, UUID> {
}
