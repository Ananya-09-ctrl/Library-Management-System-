package com.library.demo.service;

import com.library.demo.exception.ConflictException;
import com.library.demo.exception.ResourceNotFoundException;
import com.library.demo.model.Book;
import com.library.demo.repository.BookCopyRepository;
import com.library.demo.repository.BookRepository;
import com.library.demo.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final BookCopyRepository copyRepository;
    private final ReservationRepository reservationRepository;

    public List<Book> findAll(String q) {
        if (q == null || q.isBlank()) return bookRepository.findAll();
        return bookRepository.search(q.trim());
    }

    public Book get(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
    }

    @Transactional
    public Book create(Book book) {
        book.setBookId(null);
        if (bookRepository.existsByIsbn(book.getIsbn()))
            throw new ConflictException("A book with this ISBN already exists");
        return bookRepository.saveAndFlush(book);
    }

    @Transactional
    public Book update(Long id, Book in) {
        Book b = get(id);
        if (!b.getIsbn().equals(in.getIsbn()) && bookRepository.existsByIsbn(in.getIsbn()))
            throw new ConflictException("A book with this ISBN already exists");
        b.setIsbn(in.getIsbn());
        b.setTitle(in.getTitle());
        b.setAuthorName(in.getAuthorName());
        b.setPublisher(in.getPublisher());
        b.setCategory(in.getCategory());
        b.setPublicationYear(in.getPublicationYear());
        return bookRepository.saveAndFlush(b);
    }

    @Transactional
    public void delete(Long id) {
        Book b = get(id);
        if (copyRepository.countByBookId(id) > 0)
            throw new ConflictException("Book has copies; delete the copies first");
        if (reservationRepository.countByBookId(id) > 0)
            throw new ConflictException("Book has reservations; remove them first");
        bookRepository.delete(b);
    }
}
