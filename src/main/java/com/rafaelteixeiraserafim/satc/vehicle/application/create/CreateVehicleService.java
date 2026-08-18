package com.rafaelteixeiraserafim.satc.vehicle.application.create;

import com.rafaelteixeiraserafim.satc.vehicle.application.create.command.CreateVehicleCommand;
import com.rafaelteixeiraserafim.satc.vehicle.domain.Vehicle;
import com.rafaelteixeiraserafim.satc.vehicle.domain.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateVehicleService {

    private final VehicleRepository vehicleRepository;

    public CreateVehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Vehicle execute(CreateVehicleCommand command) {
        Vehicle vehicle = new Vehicle(command.year(), command.model());

        return vehicleRepository.save(vehicle);
    }
}