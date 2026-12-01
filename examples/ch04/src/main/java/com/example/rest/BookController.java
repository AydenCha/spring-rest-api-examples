package com.example.rest;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping // GET /api/books
    public List<BookDto> list() {
        return bookService.findAll();
    }

    @GetMapping("/{bookId}") // GET /api/books/{bookId}
    public BookDto detail(@PathVariable Long bookId) {
        return bookService.findById(bookId);
    }

    @ResponseStatus(HttpStatus.CREATED) // 201 Created
    @PostMapping // POST /api/books
    public BookDto create(@RequestBody BookCreateDto dto) {
        return bookService.save(dto);
    }

    @PutMapping("/{bookId}") // PUT /api/books/{bookId}
    public BookDto update(@PathVariable Long bookId, @RequestBody BookUpdateDto dto) {
        return bookService.update(bookId, dto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT) // 204 No Content
    @DeleteMapping("/{bookId}") // DELETE /api/books/{bookId}
    public void delete(@PathVariable Long bookId) {
        bookService.delete(bookId);
    }
}
