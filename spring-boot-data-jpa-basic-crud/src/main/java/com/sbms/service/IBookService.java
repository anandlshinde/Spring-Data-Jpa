package com.sbms.service;

import java.util.List;

import com.sbms.dto.BookDto;

public interface IBookService {
	void saveBook(BookDto bookDto);
	List<BookDto> getAllBooks();
	void updateBook(BookDto bookDto);
	BookDto getBookById(Long bookId);
	void deleteBook(Long bookId);
	BookDto getBookByTitle(String title);
	BookDto getBookByPrice(double price);
	BookDto getBooksByAuthor(String authorName);
}
