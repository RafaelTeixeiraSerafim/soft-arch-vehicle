package com.rafaelteixeiraserafim.satc.vehicle.dto.request;

import com.rafaelteixeiraserafim.satc.vehicle.application.create.command.CreateVehicleCommand;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreateVehicleRequest(
        @Valid @NotNull
        String model,
        @Valid
        int year
) {
    public CreateVehicleCommand toCommand() {
        return new CreateVehicleCommand(
                this.model,
                this.year
        );
    }
}