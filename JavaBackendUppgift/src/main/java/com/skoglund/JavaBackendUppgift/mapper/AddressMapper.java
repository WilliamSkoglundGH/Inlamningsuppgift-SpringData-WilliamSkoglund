package com.skoglund.JavaBackendUppgift.mapper;

import com.skoglund.JavaBackendUppgift.dto.AddressDto;
import com.skoglund.JavaBackendUppgift.entity.Address;

public final class AddressMapper {

    private AddressMapper() {
    }

    public static AddressDto toDto(Address address) {
        return new AddressDto(
                address.getStreet(),
                address.getPostalCode(),
                address.getCity()
        );
    }

    public static Address toAdress(AddressDto addressDto) {
        return new Address(
                addressDto.street(),
                addressDto.postalCode(),
                addressDto.city());
    }
}
