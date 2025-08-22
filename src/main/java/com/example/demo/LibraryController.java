package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/book")
@RequiredArgsConstructor
public class LibraryController {

    LibraryService libraryService;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return libraryService.addBook(book);
    }

    @GetMapping("/{id}")
    public BookDto getBookById(@PathVariable Long id) {
        return libraryService.getBookById(id);
    }

    @GetMapping
    public List<BookDto> getAll() {
        return libraryService.getAll();
    }

    @DeleteMapping("/{id}")
    public String removeBook(@PathVariable Long id) {
        return libraryService.removeBook(id);
    }

}
