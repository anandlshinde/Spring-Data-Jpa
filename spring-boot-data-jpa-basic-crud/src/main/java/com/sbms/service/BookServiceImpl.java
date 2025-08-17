package com.sbms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sbms.dto.BookDto;
import com.sbms.entity.Book;
import com.sbms.exception.BookNotFoundException;
import com.sbms.mapper.BookMapper;
import com.sbms.repository.BookRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class BookServiceImpl implements IBookService{
	
	private final BookRepository bookRepository;
	private final BookMapper bookMapper;
	
	@Override
	public void saveBook(BookDto bookDto) {
		Book book=bookMapper.toEntity(bookDto);
		bookRepository.save(book);
		System.out.println("Book saved successfully!");
	}

	@Override
	public List<BookDto> getAllBooks() {
		List<Book> books=bookRepository.findAll();
		List<BookDto> bookList=books.stream().map(book -> 
			bookMapper.toDto(book)
				).toList();
		return bookList;
	}

	@Override
	public void updateBook(BookDto bookDto) {
		Book book=
		bookRepository.findById(bookDto.getId())
		.orElseThrow(() -> new BookNotFoundException("Book not found with Name="+bookDto.getTitle()));
		Book updateBook=bookMapper.toEntity(bookDto);
		bookRepository.save(updateBook);
		System.out.print("Book details updated successfully with Name="+bookDto.getTitle());
	}

	@Override
	public BookDto getBookById(Long bookId) {
		Book book=
				bookRepository.findById(bookId)
				.orElseThrow(() -> new BookNotFoundException("Book not found with Id="+bookId));
		BookDto bookDto=bookMapper.toDto(book);
		return bookDto;
	}
	
	
	

	@Override
	public void deleteBook(Long bookId) {
		bookRepository.findById(bookId)
				.orElseThrow(() -> new BookNotFoundException("Book not found with Name="+bookId));
		bookRepository.deleteById(bookId);
		System.out.print("Book deleted succesfull!");
	}

	@Override
	public BookDto getBookByTitle(String title) {
		Book book=
		bookRepository.findByTitle(title)
		.orElseThrow(() -> new BookNotFoundException("Book not found with title="+title));
		BookDto bookDto=bookMapper.toDto(book);
		return bookDto;
	}

	@Override
	public BookDto getBookByPrice(double price) {
		Book book=bookRepository.getBooksByPrice(price);
		BookDto bookDto=bookMapper.toDto(book);
		return bookDto;
	}

	@Override
	public BookDto getBooksByAuthor(String authorName) {
		Book book=bookRepository.getBookByAuthor(authorName);
		BookDto bookDto=bookMapper.toDto(book);
		return bookDto;
	}

}
