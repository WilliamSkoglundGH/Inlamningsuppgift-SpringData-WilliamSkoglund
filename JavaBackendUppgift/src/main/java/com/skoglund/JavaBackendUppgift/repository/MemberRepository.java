package com.skoglund.JavaBackendUppgift.repository;

import com.skoglund.JavaBackendUppgift.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    Long findByEmail(String email);
}
