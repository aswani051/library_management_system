
package com.example.library.controller;

import com.example.library.entity.Book;
import com.example.library.service.BookService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Display all books
    @GetMapping("/books")
    public String listBooks(Model model) {

        model.addAttribute("books", bookService.getAllBooks());

        return "book";
    }

    // Open add book form
    @GetMapping("/books/new")
    public String showAddForm(Model model) {

        model.addAttribute("book", new Book());

        return "book-form";
    }

    // Save a new book
    @PostMapping("/books/save")
    public String saveBook(@ModelAttribute Book book) {

        bookService.saveBook(book);

        return "redirect:/books";
    }

    // Edit a book
    @GetMapping("/books/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {

        Book book = bookService.getBookById(id);

        if (book == null) {
            return "redirect:/books";
        }

        model.addAttribute("book", book);

        return "book-form";
    }

    // Delete a book
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id) {

        bookService.deleteBook(id);

        return "redirect:/books";
    }
}
