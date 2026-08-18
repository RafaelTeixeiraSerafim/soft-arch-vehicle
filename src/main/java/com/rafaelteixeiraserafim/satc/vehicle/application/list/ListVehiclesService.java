package com.rafaelteixeiraserafim.satc.vehicle.application.list;

import com.rafaelteixeiraserafim.satc.vehicle.domain.Vehicle;
import com.rafaelteixeiraserafim.satc.vehicle.domain.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListVehiclesService {

    private final VehicleRepository vehicleRepository;

    public ListVehiclesService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> execute() {
        return vehicleRepository.findAll();
    }
}