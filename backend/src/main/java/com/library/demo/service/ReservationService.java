package com.library.demo.service;

import com.library.demo.exception.BadRequestException;
import com.library.demo.exception.ConflictException;
import com.library.demo.exception.ResourceNotFoundException;
import com.library.demo.model.*;
import com.library.demo.repository.BookRepository;
import com.library.demo.repository.MemberRepository;
import com.library.demo.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public List<Reservation> findAll(Long memberId, Long bookId) {
        return reservationRepository.findAll().stream()
                .filter(r -> memberId == null || r.getMemberId().equals(memberId))
                .filter(r -> bookId == null || r.getBookId().equals(bookId))
                .toList();
    }

    public Reservation get(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id " + id));
    }

    @Transactional
    public Reservation create(Reservation in) {
        if (!bookRepository.existsById(in.getBookId()))
            throw new ResourceNotFoundException("Book not found with id " + in.getBookId());
        Member member = memberRepository.findById(in.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id " + in.getMemberId()));
        if (member.getMemberStatus() != MemberStatus.ACTIVE)
            throw new ConflictException("Member is not active");
        if (reservationRepository.existsByBookIdAndMemberIdAndReservationStatus(
                in.getBookId(), in.getMemberId(), ReservationStatus.ACTIVE))
            throw new ConflictException("Member already has an active reservation for this book");

        in.setReservationId(null);
        if (in.getReservationDate() == null) in.setReservationDate(LocalDate.now());
        if (in.getExpiryDate() == null) in.setExpiryDate(in.getReservationDate().plusDays(7));
        else if (in.getExpiryDate().isBefore(in.getReservationDate()))
            throw new BadRequestException("Expiry date cannot be before the reservation date");
        in.setReservationStatus(ReservationStatus.ACTIVE);
        return reservationRepository.saveAndFlush(in);
    }

    @Transactional
    public Reservation update(Long id, Reservation in) {
        Reservation r = get(id);
        if (in.getExpiryDate() != null) {
            if (in.getExpiryDate().isBefore(r.getReservationDate()))
                throw new BadRequestException("Expiry date cannot be before the reservation date");
            r.setExpiryDate(in.getExpiryDate());
        }
        ReservationStatus newStatus = in.getReservationStatus() != null ? in.getReservationStatus() : r.getReservationStatus();
        if (newStatus == ReservationStatus.ACTIVE && r.getReservationStatus() != ReservationStatus.ACTIVE
                && reservationRepository.existsByBookIdAndMemberIdAndReservationStatus(
                        r.getBookId(), r.getMemberId(), ReservationStatus.ACTIVE))
            throw new ConflictException("Member already has an active reservation for this book");
        r.setReservationStatus(newStatus);
        return reservationRepository.saveAndFlush(r);
    }

    @Transactional
    public Reservation cancel(Long id) {
        Reservation r = get(id);
        if (r.getReservationStatus() != ReservationStatus.ACTIVE)
            throw new ConflictException("Only an active reservation can be cancelled");
        r.setReservationStatus(ReservationStatus.CANCELLED);
        return reservationRepository.saveAndFlush(r);
    }

    @Transactional
    public void delete(Long id) {
        reservationRepository.delete(get(id));
    }
}
