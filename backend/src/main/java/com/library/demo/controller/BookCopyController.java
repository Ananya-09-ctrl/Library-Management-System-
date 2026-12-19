package com.library.demo.controller;

import com.library.demo.model.BookCopy;
import com.library.demo.service.BookCopyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/book-copies")
@RequiredArgsConstructor
public class BookCopyController {
    private final BookCopyService service;

    @GetMapping
    public List<BookCopy> list(@RequestParam(required = false) Long bookId) { return service.findAll(bookId); }

    @GetMapping("/{id}")
    public BookCopy get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookCopy create(@Valid @RequestBody BookCopy copy) { return service.create(copy); }

    @PutMapping("/{id}")
    public BookCopy update(@PathVariable Long id, @Valid @RequestBody BookCopy copy) { return service.update(id, copy); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
