package com.sbms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sbms.dto.BookDto;
import com.sbms.service.IBookService;

@SpringBootApplication
public class SpringBootDataJpaBasicCrudApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDataJpaBasicCrudApplication.class, args);
	}
	
	@Autowired
	private IBookService bookService;

	@Override
	public void run(String... args) throws Exception {
		
		BookDto bookDto=new BookDto();
		bookDto.setTitle("JBMS");
		bookDto.setAuthor("Anand Shinde");
		bookDto.setPrice(207);
		
		//bookService.saveBook(bookDto);
		
		bookService.getAllBooks()
		.forEach(bookObj -> System.out.print(bookObj));
		
		System.out.println(bookService.getBookById(3L));
		
		bookDto.setPrice(200);
		bookDto.setId(3L);
		bookService.updateBook(bookDto);
		
		System.out.println("Book By Id= "+bookService.getBookById(3L));
		
		System.out.print("Book By Title= "+bookService.getBookByTitle("JBMS"));
		
		System.out.print("Book By Price= "+bookService.getBookByPrice(200));
		
		System.out.print("Book By Author= "+bookService.getBooksByAuthor("Anand Shinde"));
		
		//bookService.deleteBook(2L);
		
	}

}
