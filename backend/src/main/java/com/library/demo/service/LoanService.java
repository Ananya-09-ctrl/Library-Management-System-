package com.library.demo.service;

import com.library.demo.exception.BadRequestException;
import com.library.demo.exception.ConflictException;
import com.library.demo.exception.ResourceNotFoundException;
import com.library.demo.model.*;
import com.library.demo.repository.BookCopyRepository;
import com.library.demo.repository.LoanRepository;
import com.library.demo.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookCopyRepository copyRepository;
    private final MemberRepository memberRepository;

    public List<Loan> findAll(Long memberId, Long copyId, LoanStatus status) {
        return loanRepository.findAll().stream()
                .filter(l -> memberId == null || l.getMemberId().equals(memberId))
                .filter(l -> copyId == null || l.getCopyId().equals(copyId))
                .filter(l -> status == null || l.getLoanStatus() == status)
                .toList();
    }

    public List<Loan> findOverdue() {
        return loanRepository.findByLoanStatusAndDueDateBefore(LoanStatus.ISSUED, LocalDate.now());
    }

    public Loan get(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found with id " + id));
    }

    @Transactional
    public Loan issue(Long copyId, Long memberId, LocalDate dueDate) {
        BookCopy copy = copyRepository.findById(copyId)
                .orElseThrow(() -> new ResourceNotFoundException("Book copy not found with id " + copyId));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id " + memberId));
        if (member.getMemberStatus() != MemberStatus.ACTIVE)
            throw new ConflictException("Member is not active");
        if (copy.getCopyStatus() != CopyStatus.AVAILABLE
                || loanRepository.existsByCopyIdAndLoanStatus(copyId, LoanStatus.ISSUED))
            throw new ConflictException("Copy is not available for issue");

        LocalDate today = LocalDate.now();
        LocalDate due = dueDate != null ? dueDate : today.plusDays(14);
        if (due.isBefore(today)) throw new BadRequestException("Due date cannot be in the past");

        Loan loan = new Loan();
        loan.setLoanNumber("LN-" + System.currentTimeMillis());
        loan.setCopyId(copyId);
        loan.setMemberId(memberId);
        loan.setIssueDate(today);
        loan.setDueDate(due);
        loan.setLoanStatus(LoanStatus.ISSUED);

        copy.setCopyStatus(CopyStatus.ISSUED);
        copyRepository.save(copy);
        return loanRepository.saveAndFlush(loan);
    }

    @Transactional
    public Loan returnLoan(Long id, boolean damaged) {
        Loan loan = get(id);
        if (loan.getLoanStatus() == LoanStatus.RETURNED)
            throw new ConflictException("Loan is already returned");
        BookCopy copy = copyRepository.findById(loan.getCopyId())
                .orElseThrow(() -> new ResourceNotFoundException("Book copy not found with id " + loan.getCopyId()));
        loan.setReturnDate(LocalDate.now());
        loan.setLoanStatus(LoanStatus.RETURNED);
        copy.setCopyStatus(damaged ? CopyStatus.MAINTENANCE : CopyStatus.AVAILABLE);
        copyRepository.save(copy);
        return loanRepository.saveAndFlush(loan);
    }

    @Transactional
    public Loan update(Long id, Loan in) {
        Loan loan = get(id);
        if (in.getDueDate() == null || in.getDueDate().isBefore(loan.getIssueDate()))
            throw new BadRequestException("Due date must be on or after the issue date");
        loan.setDueDate(in.getDueDate());
        return loanRepository.saveAndFlush(loan);
    }

    @Transactional
    public void delete(Long id) {
        Loan loan = get(id);
        if (loan.getLoanStatus() == LoanStatus.ISSUED)
            throw new ConflictException("Return the loan before deleting it");
        loanRepository.delete(loan);
    }
}
