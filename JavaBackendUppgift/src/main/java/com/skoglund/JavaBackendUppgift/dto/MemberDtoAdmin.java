package com.skoglund.JavaBackendUppgift.dto;

import com.skoglund.JavaBackendUppgift.entity.Address;

import java.time.LocalDate;

public record MemberDtoAdmin(Long id, String firstName, String lastName, AddressDto addressDto,
                             String email, String phone, LocalDate dateOfBirth) {
}
