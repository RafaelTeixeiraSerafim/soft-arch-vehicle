package com.rafaelteixeiraserafim.satc.vehicle.dto.response;

import java.util.List;

public record CollectionResponseDto<T>(List<T> items) {
}
