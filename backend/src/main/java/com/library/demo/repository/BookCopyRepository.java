package com.library.demo.repository;

import com.library.demo.model.BookCopy;
import com.library.demo.model.CopyStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookCopyRepository extends JpaRepository<BookCopy, Long> {
    boolean existsByAccessionNumber(String accessionNumber);
    long countByCopyStatus(CopyStatus status);
    long countByBookId(Long bookId);
}
