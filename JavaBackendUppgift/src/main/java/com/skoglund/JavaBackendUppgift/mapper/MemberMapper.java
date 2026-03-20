package com.skoglund.JavaBackendUppgift.mapper;

import com.skoglund.JavaBackendUppgift.dto.*;
import com.skoglund.JavaBackendUppgift.entity.Member;

public final class MemberMapper {

    private MemberMapper() {
    }

    public static MemberDto toDto(Member member) {
        return new MemberDto(
                member.getFirstName(),
                member.getLastName(),
                AddressMapper.toDto(member.getAdress()),
                member.getEmail(),
                member.getPhone()
        );
    }

    public static MemberDtoAdmin toDtoAdmin(Member member) {
        return new MemberDtoAdmin(
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                AddressMapper.toDto(member.getAdress()),
                member.getEmail(),
                member.getPhone(),
                member.getDateOfBirth()
        );
    }

    public static Member fromCreateMember(CreateMemberDtoAdmin member) {
        return new Member(
                member.firstName(),
                member.lastName(),
                AddressMapper.toAdress(member.addressDto()),
                member.email(),
                member.phone(),
                member.dateOfBirth()
        );
    }

    public static void applyUpdatePut(Member member, ReplaceMemberDto updateMember) {
        member.setFirstName(updateMember.firstName());
        member.setLastName(updateMember.lastName());
        member.setAdress(AddressMapper.toAdress(updateMember.addressDto()));
        member.setEmail(updateMember.email());
        member.setPhone(updateMember.phone());
        member.setDateOfBirth(updateMember.dateOfBirth());
    }

    public static void applyUpdatePatch(Member member, UpdateMemberDto updateMemberDto) {
        if (updateMemberDto.firstName() != null && !updateMemberDto.firstName().isBlank()) {
            member.setFirstName(updateMemberDto.firstName());
        }
        if (updateMemberDto.lastName() != null && !updateMemberDto.lastName().isBlank()) {
            member.setLastName(updateMemberDto.lastName());
        }
        if (updateMemberDto.addressDto() != null) {
            member.setAdress(AddressMapper.toAdress(updateMemberDto.addressDto()));
        }
        if (updateMemberDto.email() != null && !updateMemberDto.email().isBlank()) {
            member.setEmail(updateMemberDto.email());
        }
        if (updateMemberDto.phone() != null && !updateMemberDto.phone().isBlank()) {
            member.setPhone(updateMemberDto.phone());
        }
        if (updateMemberDto.dateOfBirth() != null) {
            member.setDateOfBirth(updateMemberDto.dateOfBirth());
        }
    }
}
