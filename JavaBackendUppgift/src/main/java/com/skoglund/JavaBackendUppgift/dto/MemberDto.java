package com.skoglund.JavaBackendUppgift.dto;

public record MemberDto(String firstName, String lastName, AddressDto addressDto, String email, String phone) {
}
