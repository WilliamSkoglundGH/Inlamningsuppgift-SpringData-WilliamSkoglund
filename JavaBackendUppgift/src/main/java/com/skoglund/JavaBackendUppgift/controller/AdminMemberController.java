package com.skoglund.JavaBackendUppgift.controller;

import com.skoglund.JavaBackendUppgift.dto.CreateMemberDtoAdmin;
import com.skoglund.JavaBackendUppgift.dto.MemberDtoAdmin;
import com.skoglund.JavaBackendUppgift.dto.ReplaceMemberDto;
import com.skoglund.JavaBackendUppgift.dto.UpdateMemberDto;
import com.skoglund.JavaBackendUppgift.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/admin/members")
public class AdminMemberController {

    private MemberService memberService;

    public AdminMemberController(MemberService memberService){
        this.memberService = memberService;
    }

    //Alla dessa metoder ska säkras för admin i min securityconfig klass
    //kanske retunera storleken av samlingen(alltså listan) (använda pagination)
    @GetMapping
    public ResponseEntity<List<MemberDtoAdmin>> listAllMembers(){
        return ResponseEntity.ok()
                .body(memberService.getAllMembersAdmin());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberDtoAdmin> getMember(@PathVariable Long id){
        return ResponseEntity.ok()
                .body(memberService.getMember(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberDtoAdmin> replaceMember(@PathVariable Long id,
                                                        @RequestBody @Valid ReplaceMemberDto memberRDto){
        return ResponseEntity.ok()
                .body(memberService.replaceMemberAdmin(id, memberRDto));

    }

    @PatchMapping("/{id}")
    public ResponseEntity<MemberDtoAdmin> updateMember(@PathVariable Long id,
                                                       @RequestBody @Valid UpdateMemberDto memberUDto){
        return ResponseEntity.ok()
                .body(memberService.updateMember(id, memberUDto));
    }

    @PostMapping
    public ResponseEntity<MemberDtoAdmin> createMember(@RequestBody @Valid CreateMemberDtoAdmin memberCDto){
        MemberDtoAdmin saved = memberService.addMember(memberCDto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.id()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id){
        memberService.deleteMember(id);
        return ResponseEntity.noContent().build();
    }
}
