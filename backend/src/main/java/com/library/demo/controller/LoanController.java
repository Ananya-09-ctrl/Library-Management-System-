package com.library.demo.controller;

import com.library.demo.dto.IssueRequest;
import com.library.demo.dto.ReturnRequest;
import com.library.demo.model.Loan;
import com.library.demo.model.LoanStatus;
import com.library.demo.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {
    private final LoanService service;

    @GetMapping
    public List<Loan> list(@RequestParam(required = false) Long memberId,
                           @RequestParam(required = false) Long copyId,
                           @RequestParam(required = false) LoanStatus status) {
        return service.findAll(memberId, copyId, status);
    }

    @GetMapping("/overdue")
    public List<Loan> overdue() { return service.findOverdue(); }

    @GetMapping("/{id}")
    public Loan get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Loan create(@Valid @RequestBody Loan loan) {
        return service.issue(loan.getCopyId(), loan.getMemberId(), loan.getDueDate());
    }

    @PostMapping("/issue")
    @ResponseStatus(HttpStatus.CREATED)
    public Loan issue(@Valid @RequestBody IssueRequest req) {
        return service.issue(req.copyId(), req.memberId(), req.dueDate());
    }

    @PostMapping("/{id}/return")
    public Loan returnLoan(@PathVariable Long id, @RequestBody(required = false) ReturnRequest req) {
        boolean damaged = req != null && Boolean.TRUE.equals(req.damaged());
        return service.returnLoan(id, damaged);
    }

    @PutMapping("/{id}")
    public Loan update(@PathVariable Long id, @Valid @RequestBody Loan loan) { return service.update(id, loan); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
