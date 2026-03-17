package com.skoglund.JavaBackendUppgift.controller;

import com.skoglund.JavaBackendUppgift.dto.MemberDto;
import com.skoglund.JavaBackendUppgift.dto.ReplaceMemberDto;
import com.skoglund.JavaBackendUppgift.dto.UpdateMemberDto;
import com.skoglund.JavaBackendUppgift.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mypages/members")
public class MemberController {
    private MemberService memberService;

    public MemberController(MemberService memberService){
        this.memberService = memberService;
    }

    @GetMapping
    public ResponseEntity<List<MemberDto>> findAllMembers(){
        return ResponseEntity.ok()
                .body(memberService.getAllMembers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberDto> replaceMember(@PathVariable Long id,
                                                   @RequestBody @Valid ReplaceMemberDto memberRDto){
        return ResponseEntity.ok()
                .body(memberService.replaceMember(id, memberRDto));

    }
}
