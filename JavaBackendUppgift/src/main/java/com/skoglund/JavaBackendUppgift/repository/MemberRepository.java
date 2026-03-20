package com.skoglund.JavaBackendUppgift.repository;

import com.skoglund.JavaBackendUppgift.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
}
