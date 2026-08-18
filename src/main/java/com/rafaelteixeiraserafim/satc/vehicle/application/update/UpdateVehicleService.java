package com.rafaelteixeiraserafim.satc.vehicle.application.update;

import com.rafaelteixeiraserafim.satc.vehicle.application.update.command.UpdateVehicleCommand;
import com.rafaelteixeiraserafim.satc.vehicle.domain.Vehicle;
import com.rafaelteixeiraserafim.satc.vehicle.domain.VehicleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateVehicleService {

    private final VehicleRepository vehicleRepository;

    public Vehicle execute(UpdateVehicleCommand command) {
        Vehicle vehicle = vehicleRepository.findById(command.id())
                                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        System.out.println(command);

        if (command.year().isPresent()) vehicle.setYear(command.year().get());
        if (command.model().isPresent()) vehicle.setModel(command.model().get());

        return vehicleRepository.save(vehicle);
    }
}
