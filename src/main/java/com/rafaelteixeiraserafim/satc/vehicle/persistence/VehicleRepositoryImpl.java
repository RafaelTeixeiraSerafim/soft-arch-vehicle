package com.rafaelteixeiraserafim.satc.vehicle.persistence;

import com.rafaelteixeiraserafim.satc.vehicle.domain.Vehicle;
import com.rafaelteixeiraserafim.satc.vehicle.domain.VehicleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@AllArgsConstructor
public class VehicleRepositoryImpl implements VehicleRepository {

    private final VehicleJpaRepository jpaRepository;

    @Override
    public Vehicle save(Vehicle order) {
        return jpaRepository.save(order);
    }

    @Override
    public Optional<Vehicle> findById(UUID id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Vehicle> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }
}
