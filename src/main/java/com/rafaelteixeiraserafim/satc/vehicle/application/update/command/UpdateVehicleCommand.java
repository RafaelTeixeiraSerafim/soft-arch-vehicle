package com.rafaelteixeiraserafim.satc.vehicle.application.update.command;

import com.rafaelteixeiraserafim.satc.vehicle.common.jsonnullable.JsonNullable;

import java.util.UUID;

public record UpdateVehicleCommand(
        UUID id,
        JsonNullable<String> model,
        JsonNullable<Integer> year
) {
}
