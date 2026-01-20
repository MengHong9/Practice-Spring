package org.example.practicespring.service;

import org.example.practicespring.dto.book.BookDto;
import org.example.practicespring.dto.book.BookResponseDto;
import org.example.practicespring.entity.Book;
import org.example.practicespring.exception.DuplicateException;
import org.example.practicespring.exception.ResourceNotFoundException;
import org.example.practicespring.mapper.BookMapper;
import org.example.practicespring.model.Response;
import org.example.practicespring.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookMapper bookMapper;

    public ResponseEntity<Response> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        List<BookResponseDto> dtos = bookMapper.toDtoList(books);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "get user successfully" , dtos));
    }

    public ResponseEntity<Response> createBook(BookDto bookDto) {
        if (bookRepository.existsByTitle(bookDto.getTitle())){
            throw new DuplicateException("book already exists");
        }
        Book book = bookMapper.toEntity(bookDto);
        bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(Response.success("201","success" , "add user successfully"));
    }

    public ResponseEntity<Response> updateBook(Long id,BookDto bookDto) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("This book not found with id : " + id));

        bookMapper.UpdateBook(existingBook , bookDto);
        bookRepository.save(existingBook);
        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "update book successfully"));
    }

    public ResponseEntity<Response> deleteBook(Long id) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("This book not found with id : " + id));

        bookRepository.delete(existingBook);
        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200","success" , "delete book successfully"));
    }
}
