package com.skoglund.JavaBackendUppgift.dto;

import com.skoglund.JavaBackendUppgift.entity.Address;
import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CreateMemberDtoAdmin(
        @NotBlank @Size(max = 50) @Pattern(regexp = "^[A-Za-zÅÄÖåäö]+$") String firstName,
        @NotBlank @Size(max = 50) @Pattern(regexp = "^[A-Za-zÅÄÖåäö]+$") String lastName,
        @NotNull @Valid AddressDto addressDto,
        @NotBlank @Email @Size(max = 100) String email,
        @Nullable @Size(max = 20) @Pattern(regexp = "^[0-9+\\- ]+$") String phone,
        @NotNull LocalDate dateOfBirth,
        @NotBlank @Size(max = 70) String username,
        @NotBlank @Size(max = 60) String password
        ) {
}
