package com.sbms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.sbms.entity.Book;
@Repository
public interface BookRepository extends JpaRepository<Book,Long>{
	
	Optional<Book> findByTitle(String title);
	
	@Query(name = "getBooksByPrice")
	Book getBooksByPrice(double price);
	
	@Query(name = "getBooksByAuthor",nativeQuery = true)
	Book getBookByAuthor(String authorName);
}
