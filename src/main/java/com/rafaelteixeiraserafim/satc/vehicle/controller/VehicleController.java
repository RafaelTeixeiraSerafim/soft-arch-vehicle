package com.rafaelteixeiraserafim.satc.vehicle.controller;

import com.rafaelteixeiraserafim.satc.vehicle.application.create.command.CreateVehicleCommand;
import com.rafaelteixeiraserafim.satc.vehicle.application.delete.DeleteVehicleService;
import com.rafaelteixeiraserafim.satc.vehicle.application.get.GetVehicleService;
import com.rafaelteixeiraserafim.satc.vehicle.application.list.ListVehiclesService;
import com.rafaelteixeiraserafim.satc.vehicle.application.update.UpdateVehicleService;
import com.rafaelteixeiraserafim.satc.vehicle.domain.Vehicle;
import com.rafaelteixeiraserafim.satc.vehicle.dto.request.CreateVehicleRequest;
import com.rafaelteixeiraserafim.satc.vehicle.dto.request.PatchVehicleRequest;
import com.rafaelteixeiraserafim.satc.vehicle.dto.response.VehicleResponse;
import com.rafaelteixeiraserafim.satc.vehicle.dto.response.CollectionResponseDto;
import com.rafaelteixeiraserafim.satc.vehicle.application.create.CreateVehicleService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
public class VehicleController {

    private final CreateVehicleService createVehicleService;
    private final ListVehiclesService listVehiclesService;
    private final GetVehicleService getVehicleService;
    private final DeleteVehicleService deleteVehicleService;
    private final UpdateVehicleService updateVehicleService;

    @GetMapping("/vehicles")
    public CollectionResponseDto<VehicleResponse> list() {
        List<Vehicle> vehicles = listVehiclesService.execute();

        return new CollectionResponseDto<>(vehicles.stream().map(VehicleResponse::from).toList());
    }

    @GetMapping("/vehicles/{id}")
    public VehicleResponse get(@PathVariable UUID id) {
        return VehicleResponse.from(getVehicleService.execute(id));
    }

    @PostMapping("/vehicles")
    public VehicleResponse create(@Valid @RequestBody CreateVehicleRequest request) {
        CreateVehicleCommand command = request.toCommand();

        Vehicle order = createVehicleService.execute(command);

        return VehicleResponse.from(order);
    }

    @DeleteMapping("/vehicles/{id}")
    public void delete(@PathVariable UUID id) {
        deleteVehicleService.execute(id);
    }

    @PatchMapping("/vehicles/{id}")
    public VehicleResponse update(@PathVariable UUID id, @RequestBody PatchVehicleRequest request) {
        System.out.println(request);
        return VehicleResponse.from(updateVehicleService.execute(request.toCommand(id)));
    }
}
