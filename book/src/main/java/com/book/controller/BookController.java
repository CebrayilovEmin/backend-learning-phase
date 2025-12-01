package com.book.controller;

import com.book.dao.entity.BookEntity;
import com.book.dto.BookRequestDto;
import com.book.dto.BookResponseDto;
import com.book.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/book")
@RequiredArgsConstructor
@Service
public class BookController {
    private final BookService bookService;

    @PostMapping("add")
    public void addBook(@RequestBody BookRequestDto dto){
        bookService.addBook(dto);
    }

    @GetMapping("get")
    public List<BookResponseDto> getBooks(){
        return bookService.getBooks();
    }

    @GetMapping("get/{id}")
    public BookEntity getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
    }
}
