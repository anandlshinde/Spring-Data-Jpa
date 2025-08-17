package com.sbms.mapper;

import org.springframework.stereotype.Component;

import com.sbms.dto.BookDto;
import com.sbms.entity.Book;

@Component
public class BookMapper {
	
	public Book toEntity(BookDto bookDto) {
		Book book=new Book();
		book.setTitle(bookDto.getTitle());
		book.setAuthor(bookDto.getAuthor());
		book.setPrice(bookDto.getPrice());
		book.setId(bookDto.getId());
		return book;
	}
	
	public BookDto toDto(Book book) {
		BookDto bookDto=new BookDto();
		bookDto.setTitle(book.getTitle());
		bookDto.setAuthor(book.getAuthor());
		bookDto.setPrice(book.getPrice());
		bookDto.setId(book.getId());
		return bookDto;
	}

}
