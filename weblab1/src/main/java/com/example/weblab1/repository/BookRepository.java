package com.example.weblab1.repository;

import com.example.weblab1.entity.Book;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCase(String part);
    long countByAuthorId(Long authorId);

    // Задание 10.2
    List<Book> findByPublishYearGreaterThanOrderByPublishYearAsc(int year);
}