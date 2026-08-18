package com.rafaelteixeiraserafim.satc.vehicle.dto.response;


import com.rafaelteixeiraserafim.satc.vehicle.domain.Vehicle;

import java.util.UUID;

public record VehicleResponse(
        UUID id,
        String model,
        int year
) {
    public static VehicleResponse from(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getModel(),
                vehicle.getYear()
        );
    }
}
