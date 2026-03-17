package com.skoglund.JavaBackendUppgift.service;

import com.skoglund.JavaBackendUppgift.dto.*;

import java.util.List;
import java.util.Map;

public interface MemberService {
    List<MemberDto> getAllMembers();
    List<MemberDtoAdmin> getAllMembersAdmin();
    MemberDtoAdmin getMember(Long id);
    MemberDto replaceMember(Long id, ReplaceMemberDto member);
    MemberDtoAdmin replaceMemberAdmin(Long id, ReplaceMemberDto member);
    MemberDtoAdmin updateMember(Long id, UpdateMemberDto updateMemberDto);
    MemberDtoAdmin addMember(CreateMemberDtoAdmin newMember);
    void deleteMember(Long id);
}
