package com.library.demo.repository;

import com.library.demo.model.Reservation;
import com.library.demo.model.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    boolean existsByBookIdAndMemberIdAndReservationStatus(Long bookId, Long memberId, ReservationStatus status);
    long countByBookId(Long bookId);
    long countByMemberId(Long memberId);
    long countByReservationStatus(ReservationStatus status);
}
