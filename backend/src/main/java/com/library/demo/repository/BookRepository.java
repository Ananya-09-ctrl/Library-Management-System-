package com.library.demo.repository;

import com.library.demo.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    boolean existsByIsbn(String isbn);

    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :q, '%')) "
         + "OR LOWER(b.authorName) LIKE LOWER(CONCAT('%', :q, '%')) "
         + "OR LOWER(b.isbn) LIKE LOWER(CONCAT('%', :q, '%')) "
         + "OR LOWER(b.category) LIKE LOWER(CONCAT('%', :q, '%'))")
    List<Book> search(@Param("q") String q);
}
