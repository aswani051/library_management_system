
package com.bookbackend.book.service;

import com.bookbackend.book.entity.Book;
import com.bookbackend.book.entity.BookStatus;
import com.bookbackend.book.repository.BookRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Get all books with Cache
    @Cacheable("books")
    public List<Book> getAllBook() {
        System.out.println("Fetching books from Database");
        return bookRepository.findAll();
    }

    // Add Book
    @CacheEvict(value = "books", allEntries = true)
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    // Delete Book
    @CacheEvict(value = "books", allEntries = true)
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found at the id " + id);
        }

        bookRepository.deleteById(id);
    }

    // Borrow Book
    @CacheEvict(value = "books", allEntries = true)
    public Book borrowBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        if (book.getStatus() == BookStatus.BORROWED) {
            throw new RuntimeException("Book is already borrowed");
        }

        book.setStatus(BookStatus.BORROWED);

        return bookRepository.save(book);
    }

    // Return Book
    @CacheEvict(value = "books", allEntries = true)
    public Book returnBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        book.setStatus(BookStatus.AVAILABLE);

        return bookRepository.save(book);
    }

    // Search Book
    public List<Book> searchBook(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // Available Books
    public List<Book> getAvailableBooks() {
        return bookRepository.findByStatus(BookStatus.AVAILABLE);
    }

    // Borrowed Books
    public List<Book> getBorrowedBooks() {
        return bookRepository.findByStatus(BookStatus.BORROWED);
    }
}
