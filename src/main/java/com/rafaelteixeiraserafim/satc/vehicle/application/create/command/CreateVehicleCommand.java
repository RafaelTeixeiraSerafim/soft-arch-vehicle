package com.rafaelteixeiraserafim.satc.vehicle.application.create.command;

public record CreateVehicleCommand(
        String model,
        int year
) {
}
