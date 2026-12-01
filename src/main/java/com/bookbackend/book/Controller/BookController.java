package com.bookbackend.book.Controller;


import com.bookbackend.book.entity.Book;
import com.bookbackend.book.entity.BookStatus;
import com.bookbackend.book.service.BookService;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController {


    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping
    public  ResponseEntity<List<Book>> getAllBook(){
        List<Book> books = bookService.getAllBook();
        return ResponseEntity.ok(books);
    }
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBook(@RequestParam String title) {
        List<Book> books = bookService.searchBook(title);
        return ResponseEntity.ok(books);
    }

    @PostMapping
    public ResponseEntity addBook(@RequestBody Book Book){
        if(Book.getTitle() == null|| Book.getTitle().isBlank() || Book.getTitle().length() < 3){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Book title cannot be empty");
        }
        Book savedBook = bookService.addBook(Book);
        if (Book.getAuthor() == null || Book.getAuthor().isBlank())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please fill the author");

        if (Book.getCategory() == null || Book.getCategory().isBlank())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("please enter the category");

        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/borrow/{id}")
    public ResponseEntity<Book> borrowBook(@PathVariable Long id) {

        Book book = bookService.borrowBook(id);
        return ResponseEntity.ok(book);
    }
    @PutMapping("/return/{id}")
    public ResponseEntity<Book> returnBook(@PathVariable Long id) {

        Book book = bookService.returnBook(id);

        return ResponseEntity.ok(book);
    }
    @GetMapping("/available")
    public ResponseEntity<List<Book>> getAvailableBook(){
        List<Book> books = bookService.getAvailableBooks();
        return ResponseEntity.ok(books);
    }
    @GetMapping("/borrowed")
    public ResponseEntity<List<Book>> getBorrowedBook(){
        List<Book> books = bookService.getBorrowedBooks();
        return ResponseEntity.ok(books);
    }
}
