package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryService {
    BookRepository bookRepository;

    public Book addBook(Book book) {
        return bookRepository.saveAndFlush(book);
    }

    public BookDto getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String.format("Книги с id = %d не найдено", id)));
        return Mapper.bookToDto(book);
    }

    public List<BookDto> getAll() {
        return bookRepository.findAll().stream().map(Mapper::bookToDto).toList();
    }

    public String removeBook(Long id) {
        bookRepository.deleteById(id);
        return "Удалено";
    }
}
