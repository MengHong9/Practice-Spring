package org.example.practicespring.controller;

import jakarta.validation.Valid;
import org.example.practicespring.dto.book.BookDto;
import org.example.practicespring.model.Response;
import org.example.practicespring.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    @Autowired
    BookService bookService;

    @GetMapping
    public ResponseEntity<Response> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PostMapping
    public ResponseEntity<Response> addBook( @RequestBody BookDto bookDto) {
        return bookService.createBook(bookDto);
    }

    @PutMapping("{id}")
    public ResponseEntity<Response> updateBook(@PathVariable("id") Long id, @RequestBody BookDto bookDto) {
        return bookService.updateBook(id, bookDto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Response> deleteBook(@PathVariable("id") Long id) {
        return bookService.deleteBook(id);
    }
}
