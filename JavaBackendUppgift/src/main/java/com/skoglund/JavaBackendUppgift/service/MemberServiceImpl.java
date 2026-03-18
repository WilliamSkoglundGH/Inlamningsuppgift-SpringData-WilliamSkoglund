package com.skoglund.JavaBackendUppgift.service;

import com.skoglund.JavaBackendUppgift.dto.*;
import com.skoglund.JavaBackendUppgift.entity.AppUser;
import com.skoglund.JavaBackendUppgift.entity.Member;
import com.skoglund.JavaBackendUppgift.exception.MemberNotFoundException;
import com.skoglund.JavaBackendUppgift.exception.TryingToUpdateOtherUserException;
import com.skoglund.JavaBackendUppgift.mapper.MemberMapper;
import com.skoglund.JavaBackendUppgift.repository.AppUserRepository;
import com.skoglund.JavaBackendUppgift.repository.MemberRepository;
import org.springframework.boot.actuate.endpoint.SecurityContext;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.security.auth.login.LoginContext;
import java.net.Authenticator;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {

    private MemberRepository memberRepository;
    private AppUserRepository appUserRepository;
    private PasswordEncoder passwordEncoder;

    public MemberServiceImpl(MemberRepository memberRepository, AppUserRepository appUserRepository,
                             PasswordEncoder passwordEncoder){
        this.memberRepository = memberRepository;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    //ALLA ADMIN METODER SKA SÄKRAS MED METHOD SECURITY FÖR ATT SÄKERSTÄLLA ATT DESSA INTE KAN
    //RÅKA ANVÄNDAS I MEMBERCONTROLLEN

    @Override
    @Transactional(readOnly = true)
    public List<MemberDto> getAllMembers() {
        return memberRepository.findAll().stream()
                .map(member -> MemberMapper.toDto(member)).toList();
    }

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('ADMIN')")
    public List<MemberDtoAdmin> getAllMembersAdmin() {
        return memberRepository.findAll().stream()
                .map(member -> MemberMapper.toDtoAdmin(member))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('ADMIN')")
    public MemberDtoAdmin getMember(Long id) {
        return memberRepository.findById(id).map(member -> MemberMapper.toDtoAdmin(member))
                .orElseThrow(() -> new MemberNotFoundException(id));
    }

    @Override
    @Transactional
    public MemberDto replaceMember(Long id, ReplaceMemberDto memberDto) {
        Member member = memberRepository.findById(id)
                        .orElseThrow(() -> new MemberNotFoundException(id));

        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        AppUser loggedInMember = appUserRepository.findByUsername(userName)
                .orElseThrow(() -> new AccessDeniedException("Ingen ägare kopplad"));

        if(id.equals(loggedInMember.getMember().getId())){
            MemberMapper.applyUpdatePut(member, memberDto);
            Member saved = memberRepository.save(member);
            return MemberMapper.toDto(saved);
        }
        throw new TryingToUpdateOtherUserException();
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public MemberDtoAdmin replaceMemberAdmin(Long id, ReplaceMemberDto memberDto) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
        MemberMapper.applyUpdatePut(member, memberDto);
        Member saved = memberRepository.save(member);
        return MemberMapper.toDtoAdmin(saved);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public MemberDtoAdmin updateMember(Long id, UpdateMemberDto updateMemberDto) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
        MemberMapper.applyUpdatePatch(member, updateMemberDto);
        Member savedMember = memberRepository.save(member);
        return MemberMapper.toDtoAdmin(savedMember);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public MemberDtoAdmin addMember(CreateMemberDtoAdmin newMember) {
        Member member = MemberMapper.fromCreateMember(newMember);
        Member saved = memberRepository.save(member);

        AppUser appUser = new AppUser(
                newMember.username(),
                passwordEncoder.encode(newMember.password()),
                saved
        );
        appUserRepository.save(appUser);

        return MemberMapper.toDtoAdmin(saved);
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteMember(Long id) {
        if(!memberRepository.existsById(id)){
            throw new MemberNotFoundException(id);
        }
        appUserRepository.deleteByMemberId(id);
        memberRepository.deleteById(id);
    }
}
