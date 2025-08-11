package in.bookstore.main;
import in.bookstore.main.serrvicecontroller.bookservice;
import in.bookstore.main.serrvicecontroller.bookserviceimpl;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.bookstore.main.entity.Book;

@SpringBootApplication
public class BookStoreManagementSystemApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(BookStoreManagementSystemApplication.class, args);

        bookservice service = context.getBean(bookserviceimpl.class);
       
        

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Book Store Management ===");
            System.out.println("0: Exit");
            System.out.println("1: Add Book");
            System.out.println("2: Get Book by ID");
            System.out.println("3: Update Book by ID");
            System.out.println("4: Delete Book by ID");
            System.out.println("5: Get All Books");
            System.out.print("Select an option: ");

            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 0:
                    System.out.println("Exiting the application. Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;

                case 1:
                    Book bookToAdd = new Book();
                    System.out.print("Enter book title: ");
                    bookToAdd.setTitle(scanner.nextLine());

                    System.out.print("Enter author name: ");
                    bookToAdd.setAuthor(scanner.nextLine());

                    System.out.print("Enter price: ");
                    bookToAdd.setPrice(scanner.nextDouble());
                    scanner.nextLine(); // consume newline

                    System.out.print("Enter image URL: ");
                    bookToAdd.setImageurl(scanner.nextLine());

                    boolean addStatus = service.addbookdetails(bookToAdd);
                    if (addStatus) {
                        System.out.println("Book successfully added with ID: " + bookToAdd.getBookid());
                    } else {
                        System.out.println("Error adding book.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    int getId = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    Book foundBook = service.getBookdetailsbyId(getId);
                    if (foundBook != null) {
                        System.out.println("Book Found: " + foundBook);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 3:
                	System.out.print("Enter Book ID to update price: ");
                	int updateId = scanner.nextInt();
                	scanner.nextLine(); // consume newline

                	Book existingBook = service.getBookdetailsbyId(updateId);

                	if (existingBook == null) {
                	    System.out.println("Book not found.");
                	    break;
                	}

                	System.out.print("Enter new price: ");
                	double newPrice = scanner.nextDouble();
                	scanner.nextLine(); // consume newline

                	existingBook.setPrice(newPrice);

                	boolean updateStatus = service.updatebookdetails(updateId, existingBook);
                	if (updateStatus) {
                	    System.out.println("Book price updated successfully.");
                	} else {
                	    System.out.println("Error updating book price.");
                	}
                	break;


                case 4:
                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    boolean deleteStatus = service.deletebookbyid(deleteId);
                    if (deleteStatus) {
                        System.out.println("Book deleted successfully.");
                    } else {
                        System.out.println("Error deleting book or book not found.");
                    }
                    break;

                case 5:
                    List<Book> allBooks = service.getallbookdetails();
                    if (allBooks.isEmpty()) {
                        System.out.println("No books found.");
                    } else {
                        System.out.println("Books List:");
                        for (Book b : allBooks) {
                            System.out.println("Book id : " + b.getBookid() + " Title : " + b.getTitle() + " Author Name : " + b.getAuthor() + 
                            		" price : " + b.getPrice());
                            
                            System.out.println("----------------------------------------");
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid option. Please select a valid number.");
                    break;
            }
        }
    }
}