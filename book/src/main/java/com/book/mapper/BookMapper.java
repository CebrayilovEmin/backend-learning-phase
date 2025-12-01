package com.book.mapper;

import com.book.dao.entity.BookEntity;
import com.book.dto.BookRequestDto;
import com.book.dto.BookResponseDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static ch.qos.logback.classic.spi.ThrowableProxyVO.build;

@Component
public class BookMapper {
    public BookEntity dtoToEntity(BookRequestDto dto){
        BookEntity entity = BookEntity.builder().title(dto.getTitle()).author(dto.getAuthor()).page(dto.getPage()).price(dto.getPrice()).build();
        return entity;
    }

    public List<BookEntity> dtoToEntityList(List<BookRequestDto> dto){
        return dto.stream().map(this::dtoToEntity).toList();
    }
    
    public BookResponseDto entityToDto(BookEntity entity){
        return BookResponseDto.builder().title(entity.getTitle()).author(entity.getAuthor()).page(entity.getPage()).price(entity.getPrice()).build();
    }

    public List<BookResponseDto> entityToDtoList(List<BookEntity> entity){
//        return entity.stream().map(this::etntityToDto).toList();

        List<BookResponseDto> dtos = new ArrayList<>();
        for(BookEntity e : entity){
            dtos.add(entityToDto(e));
        }
        return dtos;
    }
}
