package com.library.demo.repository;

import com.library.demo.model.Loan;
import com.library.demo.model.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    boolean existsByCopyIdAndLoanStatus(Long copyId, LoanStatus status);
    long countByLoanStatus(LoanStatus status);
    long countByCopyId(Long copyId);
    long countByMemberId(Long memberId);
    List<Loan> findByLoanStatusAndDueDateBefore(LoanStatus status, LocalDate date);
}
