package com.app.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "books",
       indexes = {
           @Index(name = "idx_books_library", columnList = "library_id"),
           @Index(name = "idx_books_isbn", columnList = "library_id,isbn")
       })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "UUID")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "library_id", nullable = false)
    private Library library;

    @Column(nullable = false, length = 500)
    private String title;

    @Column(length = 20)
    private String isbn;

    @Column(length = 500)
    private String authors;

    @Column(length = 255)
    private String publisher;

    @Column(length = 50)
    private String edition;

    @Column(name = "edition_year")
    private Integer editionYear;

    @Column(length = 100)
    private String genre;

    @Column(length = 100)
    private String subject;

    @Column(length = 50)
    @Builder.Default
    private String language = "English";

    @Column(name = "classification_code", length = 50)
    private String classificationCode;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "cover_image_url", columnDefinition = "TEXT")
    private String coverImageUrl;

    @Column(columnDefinition = "TEXT")
    private String description;

    // PostgreSQL TEXT[] mapping
    @ElementCollection
    @CollectionTable(name = "book_tags", joinColumns = @JoinColumn(name = "book_id"))
    @Column(name = "tag")
    private List<String> tags;

    @Column(name = "total_copies", nullable = false)
    @Builder.Default
    private Integer totalCopies = 0;

    @Column(name = "available_copies", nullable = false)
    @Builder.Default
    private Integer availableCopies = 0;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;
}