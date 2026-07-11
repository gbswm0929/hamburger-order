package com.asdf.hamburgerkiosk.repository;

import com.asdf.hamburgerkiosk.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, String> {
    Optional<Member> findByPhone(String phone);

    boolean existsByPhone(String phone);
}
