package com.example.book_management_system.service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.example.book_management_system.model.Book;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger();

    public BookService() {
        // Optional: Add some initial books for testing
        books.add(new Book(idCounter.incrementAndGet(), "The Hitchhiker's Guide to the Galaxy", "Douglas Adams"));
        books.add(new Book(idCounter.incrementAndGet(), "1984", "George Orwell"));
    }

    public Book addBook(Book book) {
        book.setId(idCounter.incrementAndGet()); // Assign a unique ID
        books.add(book); // Stores it in an in-memory list 
        return book;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books); // Return a copy to prevent external modification
    }
}