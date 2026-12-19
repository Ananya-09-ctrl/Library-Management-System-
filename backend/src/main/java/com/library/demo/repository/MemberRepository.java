package com.library.demo.repository;

import com.library.demo.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    boolean existsByMembershipNumber(String membershipNumber);
    boolean existsByEmail(String email);

    @Query("SELECT m FROM Member m WHERE LOWER(m.fullName) LIKE LOWER(CONCAT('%', :q, '%')) "
         + "OR LOWER(m.membershipNumber) LIKE LOWER(CONCAT('%', :q, '%')) "
         + "OR LOWER(m.email) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<Member> search(@Param("q") String q);
}
