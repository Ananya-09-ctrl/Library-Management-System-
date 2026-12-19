package com.library.demo.service;

import com.library.demo.exception.ConflictException;
import com.library.demo.exception.ResourceNotFoundException;
import com.library.demo.model.Member;
import com.library.demo.model.MemberStatus;
import com.library.demo.repository.LoanRepository;
import com.library.demo.repository.MemberRepository;
import com.library.demo.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;
    private final ReservationRepository reservationRepository;

    public List<Member> findAll(String q) {
        if (q == null || q.isBlank()) return memberRepository.findAll();
        return memberRepository.search(q.trim());
    }

    public Member get(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id " + id));
    }

    @Transactional
    public Member create(Member m) {
        m.setMemberId(null);
        if (memberRepository.existsByMembershipNumber(m.getMembershipNumber()))
            throw new ConflictException("Membership number already exists");
        if (memberRepository.existsByEmail(m.getEmail()))
            throw new ConflictException("Email already registered");
        if (m.getJoinDate() == null) m.setJoinDate(LocalDate.now());
        if (m.getMemberStatus() == null) m.setMemberStatus(MemberStatus.ACTIVE);
        return memberRepository.saveAndFlush(m);
    }

    @Transactional
    public Member update(Long id, Member in) {
        Member m = get(id);
        if (!m.getMembershipNumber().equals(in.getMembershipNumber())
                && memberRepository.existsByMembershipNumber(in.getMembershipNumber()))
            throw new ConflictException("Membership number already exists");
        if (!m.getEmail().equals(in.getEmail()) && memberRepository.existsByEmail(in.getEmail()))
            throw new ConflictException("Email already registered");
        m.setMembershipNumber(in.getMembershipNumber());
        m.setFullName(in.getFullName());
        m.setEmail(in.getEmail());
        m.setPhone(in.getPhone());
        if (in.getJoinDate() != null) m.setJoinDate(in.getJoinDate());
        if (in.getMemberStatus() != null) m.setMemberStatus(in.getMemberStatus());
        return memberRepository.saveAndFlush(m);
    }

    @Transactional
    public void delete(Long id) {
        Member m = get(id);
        if (loanRepository.countByMemberId(id) > 0 || reservationRepository.countByMemberId(id) > 0)
            throw new ConflictException("Member has loan/reservation history; set status to INACTIVE instead");
        memberRepository.delete(m);
    }
}
