package com.rafaelteixeiraserafim.satc.vehicle.dto.request;

import com.rafaelteixeiraserafim.satc.vehicle.application.update.command.UpdateVehicleCommand;

import java.util.UUID;

public record PatchVehicleRequest(
        JsonNullable<String> model,
        JsonNullable<Integer> year
) {
    public UpdateVehicleCommand toCommand(UUID id) {
        return new UpdateVehicleCommand(id, model, year);
    }
}
