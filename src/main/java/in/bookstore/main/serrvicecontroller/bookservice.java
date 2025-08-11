package in.bookstore.main.serrvicecontroller;

import java.util.List;

import org.springframework.stereotype.Service;

import in.bookstore.main.entity.Book;

public interface bookservice {
    public boolean addbookdetails(Book book);
    
    public Book getBookdetailsbyId(int id);
    public boolean updatebookdetails(int id , Book book);
    public boolean deletebookbyid(int id);

	public List<Book> getallbookdetails();

    
}
