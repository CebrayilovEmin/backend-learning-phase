package com.book.service;

import com.book.dao.entity.BookEntity;
import com.book.dto.BookRequestDto;
import com.book.dto.BookResponseDto;

import java.util.List;

public interface BookService {
    void addBook(BookRequestDto dto);
    public List<BookResponseDto> getBooks();
    void addBookList(List<BookRequestDto> dto);
    BookEntity getBookById(Long id);
}
