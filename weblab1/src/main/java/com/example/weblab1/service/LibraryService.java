package com.example.weblab1.service;

import com.example.weblab1.entity.Author;
import com.example.weblab1.entity.Book;
import com.example.weblab1.repository.AuthorRepository;
import com.example.weblab1.repository.BookRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class LibraryService {
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public LibraryService(AuthorRepository authorRepository,
                          BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    // Находит автора по имени или создает нового
    public Author addAuthor(String name) {
        return authorRepository.findByName(name)
                .orElseGet(() -> authorRepository.save(new Author(name)));
    }

    public Book addBook(String title, int year, Author author) {
        return bookRepository.save(new Book(title, year, author));
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public List<Book> searchBooks(String part) {
        return bookRepository.findByTitleContainingIgnoreCase(part);
    }

    // Меняет год издания у всех книг, в названии которых есть part
    public void changeYear(String part, int newYear) {
        for (Book book : bookRepository.findByTitleContainingIgnoreCase(part)) {
            book.setPublishYear(newYear);
            bookRepository.save(book);
        }
    }

    // Удаляет все книги, в названии которых есть part
    public void deleteBooks(String part) {
        bookRepository.deleteAll(
                bookRepository.findByTitleContainingIgnoreCase(part));
    }

    public long countBooks(Author author) {
        return bookRepository.countByAuthorId(author.getId());
    }

    // Задание 10.2
    public List<Book> getBooksAfter(int year) {
        return bookRepository.findByPublishYearGreaterThanOrderByPublishYearAsc(year);
    }
}