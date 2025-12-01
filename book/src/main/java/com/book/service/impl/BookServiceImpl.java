package com.book.service.impl;

import com.book.dao.entity.BookEntity;
import com.book.dao.repository.BookRepository;
import com.book.dto.BookRequestDto;
import com.book.dto.BookResponseDto;
import com.book.mapper.BookMapper;
import com.book.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    @Override
    public void addBook(BookRequestDto dto) {
        bookRepository.save(bookMapper.dtoToEntity(dto));

    }

    @Override
    public List<BookResponseDto> getBooks() {
        return bookMapper.entityToDtoList(bookRepository.findAll());
    }


    @Override
    public void addBookList(List<BookRequestDto> dto) {
        bookRepository.saveAll(bookMapper.dtoToEntityList(dto));
    }

    @Override
    public BookEntity getBookById(Long id) {
        Optional<BookEntity> book = bookRepository.findById(id);
        if(book.isEmpty()){
            throw new RuntimeException();
        }

        BookEntity book1 = book.get();
        return book1;
    }
}
