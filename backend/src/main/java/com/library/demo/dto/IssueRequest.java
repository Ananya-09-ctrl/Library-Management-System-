package com.library.demo.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record IssueRequest(
        @NotNull(message = "copyId is required") Long copyId,
        @NotNull(message = "memberId is required") Long memberId,
        LocalDate dueDate) {
}
