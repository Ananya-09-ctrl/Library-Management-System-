package com.library.demo.service;

import com.library.demo.exception.ConflictException;
import com.library.demo.exception.ResourceNotFoundException;
import com.library.demo.model.BookCopy;
import com.library.demo.model.CopyStatus;
import com.library.demo.repository.BookCopyRepository;
import com.library.demo.repository.BookRepository;
import com.library.demo.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookCopyService {
    private final BookCopyRepository copyRepository;
    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;

    public List<BookCopy> findAll(Long bookId) {
        return copyRepository.findAll().stream()
                .filter(c -> bookId == null || c.getBookId().equals(bookId))
                .toList();
    }

    public BookCopy get(Long id) {
        return copyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book copy not found with id " + id));
    }

    @Transactional
    public BookCopy create(BookCopy c) {
        c.setCopyId(null);
        if (!bookRepository.existsById(c.getBookId()))
            throw new ResourceNotFoundException("Book not found with id " + c.getBookId());
        if (copyRepository.existsByAccessionNumber(c.getAccessionNumber()))
            throw new ConflictException("Accession number already exists");
        if (c.getCopyStatus() == null) c.setCopyStatus(CopyStatus.AVAILABLE);
        return copyRepository.saveAndFlush(c);
    }

    @Transactional
    public BookCopy update(Long id, BookCopy in) {
        BookCopy c = get(id);
        if (!bookRepository.existsById(in.getBookId()))
            throw new ResourceNotFoundException("Book not found with id " + in.getBookId());
        if (!c.getAccessionNumber().equals(in.getAccessionNumber())
                && copyRepository.existsByAccessionNumber(in.getAccessionNumber()))
            throw new ConflictException("Accession number already exists");
        c.setBookId(in.getBookId());
        c.setAccessionNumber(in.getAccessionNumber());
        c.setShelfLocation(in.getShelfLocation());
        c.setConditionNotes(in.getConditionNotes());
        if (in.getCopyStatus() != null) c.setCopyStatus(in.getCopyStatus());
        return copyRepository.saveAndFlush(c);
    }

    @Transactional
    public void delete(Long id) {
        BookCopy c = get(id);
        if (loanRepository.countByCopyId(id) > 0)
            throw new ConflictException("Copy has loan history; set its status to MAINTENANCE instead");
        copyRepository.delete(c);
    }
}
