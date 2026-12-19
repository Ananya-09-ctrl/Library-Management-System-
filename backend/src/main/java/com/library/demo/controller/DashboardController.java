package com.library.demo.controller;

import com.library.demo.model.CopyStatus;
import com.library.demo.model.LoanStatus;
import com.library.demo.model.ReservationStatus;
import com.library.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final BookRepository bookRepository;
    private final BookCopyRepository copyRepository;
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;
    private final ReservationRepository reservationRepository;

    @GetMapping
    public Map<String, Object> summary() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("totalBooks", bookRepository.count());
        m.put("totalCopies", copyRepository.count());
        m.put("totalMembers", memberRepository.count());
        m.put("availableCopies", copyRepository.countByCopyStatus(CopyStatus.AVAILABLE));
        m.put("activeLoans", loanRepository.countByLoanStatus(LoanStatus.ISSUED));
        m.put("overdueCount", loanRepository
                .findByLoanStatusAndDueDateBefore(LoanStatus.ISSUED, LocalDate.now()).size());
        m.put("activeReservations", reservationRepository.countByReservationStatus(ReservationStatus.ACTIVE));
        return m;
    }
}
