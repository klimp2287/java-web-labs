package com.example.weblab1;

import com.example.weblab1.entity.Author;
import com.example.weblab1.entity.Book;
import com.example.weblab1.service.LibraryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class LibraryRunner implements CommandLineRunner {

    private final LibraryService service;

    public LibraryRunner(LibraryService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        // CREATE: добавляем данные, только если книг еще нет
        if (service.getAllBooks().isEmpty()) {
            Author tolstoy = service.addAuthor("Лев Толстой");
            Author chekhov = service.addAuthor("Антон Чехов");

            service.addBook("Война и мир", 1869, tolstoy);
            service.addBook("Анна Каренина", 1877, tolstoy);
            service.addBook("Вишневый сад", 1904, chekhov);
            // Год указан с ошибкой специально: исправим его ниже
            service.addBook("Палата №6", 1982, chekhov);
        }

        // READ: все книги
        System.out.println("=== Все книги ===");
        for (Book book : service.getAllBooks()) {
            System.out.println(book.getId() + ". " + book.getTitle()
                    + " (" + book.getPublishYear() + "), автор: "
                    + book.getAuthor().getName());
        }

        // READ: поиск по части названия
        System.out.println("=== Поиск по слову 'война' ===");
        for (Book book : service.searchBooks("война")) {
            System.out.println(book.getTitle());
        }

        // UPDATE: исправляем год издания
        service.changeYear("палата", 1892);

        // DELETE: удаляем книгу
        service.deleteBooks("каренина");

        // Сколько книг у каждого автора
        System.out.println("=== Количество книг у авторов ===");
        for (Author author : service.getAllAuthors()) {
            System.out.println(author.getName() + ": "
                    + service.countBooks(author));
        }


        // Задание 10.2
        System.out.println("=== Книги изданные после 1880 года ===");
        for (Book book : service.getBooksAfter(1880)) {
            System.out.println(book.getTitle() + ": "
                    + book.getPublishYear());
        }

        // Задание 10.3
        if (service.searchBooks("капитанская").isEmpty()) {
            Author pushkin = service.addAuthor("Александр Пушкин");
            service.addBook("Капитанская дочка", 1836, pushkin);
        }
    }
}