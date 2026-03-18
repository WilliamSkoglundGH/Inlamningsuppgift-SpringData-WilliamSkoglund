package com.skoglund.JavaBackendUppgift.repository;

import com.skoglund.JavaBackendUppgift.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
    void deleteByMemberId(Long memberId);
}
