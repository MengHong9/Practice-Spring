package org.example.practicespring.mapper;

import org.example.practicespring.dto.book.BookDto;
import org.example.practicespring.dto.book.BookResponseDto;
import org.example.practicespring.entity.Book;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookMapper {

    public Book toEntity(BookDto dto) {
        Book book = new Book();
//        book.setId(dto.getId());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPublisher(dto.getPublisher());
        return book;
    }

    public BookResponseDto toDto(Book book) {
        BookResponseDto dto = new BookResponseDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPublisher(book.getPublisher());
        dto.setCreatedAt(book.getCreatedAt());
        dto.setUpdatedAt(book.getUpdatedAt());
        return dto;
    }

    public List<BookResponseDto> toDtoList(List<Book> entities) {
        if (entities == null || entities.isEmpty()){
            return new ArrayList<>();
        }
        return entities.stream().map(entity -> toDto(entity)).collect(Collectors.toList());
    }

    public void UpdateBook(Book book,BookDto dto) {
        if (book == null || dto == null) {
            return;
        }
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPublisher(dto.getPublisher());
    }

}
