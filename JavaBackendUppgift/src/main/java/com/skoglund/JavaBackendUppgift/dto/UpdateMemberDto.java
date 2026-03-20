package com.skoglund.JavaBackendUppgift.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record UpdateMemberDto(
        @Nullable @Size(max = 50) @Pattern(regexp = "^[A-Za-zÅÄÖåäö]+$") String firstName,
        @Nullable @Size(max = 50) @Pattern(regexp = "^[A-Za-zÅÄÖåäö]+$") String lastName,
        @Nullable @Valid AddressDto addressDto,
        @Nullable @Email @Size(max = 100) String email,
        @Nullable @Size(max = 20) @Pattern(regexp = "^[0-9+\\- ]+$") String phone,
        @Nullable LocalDate dateOfBirth
) {
}
