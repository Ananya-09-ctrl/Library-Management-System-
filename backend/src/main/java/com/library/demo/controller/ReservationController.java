package com.library.demo.controller;

import com.library.demo.model.Reservation;
import com.library.demo.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService service;

    @GetMapping
    public List<Reservation> list(@RequestParam(required = false) Long memberId,
                                  @RequestParam(required = false) Long bookId) {
        return service.findAll(memberId, bookId);
    }

    @GetMapping("/{id}")
    public Reservation get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation create(@Valid @RequestBody Reservation r) { return service.create(r); }

    @PutMapping("/{id}")
    public Reservation update(@PathVariable Long id, @Valid @RequestBody Reservation r) { return service.update(id, r); }

    @PostMapping("/{id}/cancel")
    public Reservation cancel(@PathVariable Long id) { return service.cancel(id); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
