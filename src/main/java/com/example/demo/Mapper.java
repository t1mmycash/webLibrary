package com.example.demo;

public class Mapper {
    public static BookDto bookToDto(Book book) {
        return BookDto.builder()
                .author(book.getAuthor())
                .title(book.getTitle())
                .build();
    }
}
