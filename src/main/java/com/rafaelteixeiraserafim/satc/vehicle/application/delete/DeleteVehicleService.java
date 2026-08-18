package com.rafaelteixeiraserafim.satc.vehicle.application.delete;

import com.rafaelteixeiraserafim.satc.vehicle.domain.VehicleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class DeleteVehicleService {

    private final VehicleRepository vehicleRepository;

    public void execute(UUID id) {
        vehicleRepository.deleteById(id);
    }
}
