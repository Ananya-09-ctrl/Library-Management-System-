package com.library.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;

    @NotBlank(message = "ISBN is required")
    @Size(max = 20, message = "ISBN must be at most 20 characters")
    @Column(nullable = false, unique = true, length = 20)
    private String isbn;

    @NotBlank(message = "Title is required")
    @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String title;

    @NotBlank(message = "Author name is required")
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String authorName;

    @Size(max = 150)
    private String publisher;

    @Size(max = 100)
    private String category;

    @Min(value = 1000, message = "Publication year must be 4 digits")
    @Max(value = 2100, message = "Publication year is invalid")
    private Integer publicationYear;
}
