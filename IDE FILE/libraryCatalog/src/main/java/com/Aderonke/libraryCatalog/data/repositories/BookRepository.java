package com.Aderonke.libraryCatalog.data.repositories;

import com.Aderonke.libraryCatalog.data.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, UUID> {
    boolean existsByTitle(String title);

    Optional<Book> findByTitle(String title);
}
