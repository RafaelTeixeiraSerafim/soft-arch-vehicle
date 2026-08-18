package com.rafaelteixeiraserafim.satc.vehicle.application.get;

import com.rafaelteixeiraserafim.satc.vehicle.domain.Vehicle;
import com.rafaelteixeiraserafim.satc.vehicle.domain.VehicleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class GetVehicleService {

    private final VehicleRepository vehicleRepository;

    public Vehicle execute(UUID id) {
        return vehicleRepository.findById(id)
                              .orElseThrow(() -> new RuntimeException("Vehicle not found"));
    }
}
