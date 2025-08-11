package in.bookstore.main.serrvicecontroller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.bookstore.main.entity.Book;
import in.bookstore.main.repository.BookRepository;


@Service
public  class bookserviceimpl implements bookservice{
    @Autowired
	BookRepository bookRepository;
	@Override
	public boolean addbookdetails(Book book) {
		 boolean status = false;
		 
		 try {
			 bookRepository.save(book);
			 status = true;
		 }
		 catch(Exception e) {
			 e.printStackTrace();
			 status = false;
		 }
		 return status;
	}
	@Override
	public boolean updatebookdetails(int id, Book book) {
	      boolean status = false;
	      
	      try{
	    	  Book book1 = getBookdetailsbyId(id);
	    	  
	    	 if(book1 != null) {
	    		  if(book.getPrice() > 0) {
	    			  book1.setPrice(book.getPrice());
	    		  }
	    		  bookRepository.save(book1);
	    		  status = true;
	      }
	      }
	      catch(Exception e) {
	    	  e.printStackTrace();
	    	  status = false;
	      }
	      return status;
	}
	@Override
	public boolean deletebookbyid(int id) {
	    boolean status = false;
	    try {
	        if (bookRepository.existsById(id)) {
	            bookRepository.deleteById(id);
	            status = true;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        status = false;
	    }
	    return status;
	}

	@Override
	public Book getBookdetailsbyId(int id) {
Optional<Book> existingbook = bookRepository.findById(id);
		
		if(existingbook.isPresent()) {
			return existingbook.get();
			
		}
		System.out.println("student not found");
		return null;
	}
	@Override
	public List<Book> getallbookdetails() {
		return bookRepository.findAll();

	}
	
	
}
