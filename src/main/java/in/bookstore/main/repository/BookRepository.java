package in.bookstore.main.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.bookstore.main.entity.Book;

public interface BookRepository extends JpaRepository<Book , Integer>{
	   
		
}
