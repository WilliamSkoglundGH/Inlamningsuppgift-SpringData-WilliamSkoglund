package com.skoglund.JavaBackendUppgift.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddressDto(
        @NotBlank @Size(max = 100) String street,
        @NotBlank @Size(max = 20) String postalCode,
        @NotBlank @Size(max = 50) String city
) {
}
