package in.akashnaik.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.akashnaik.entity.Book;
import in.akashnaik.service.BookService;

@RestController
public class BookRestController {
	@Autowired
	private BookService bookService;
	
	@GetMapping("/")
	public ResponseEntity<String> getWelcomeMsg() {
		String msg="Welcome to AKASH Book App";
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
	@PostMapping("/book")
	public ResponseEntity<String> addBook(@RequestBody Book book){
		String msg= bookService.upsertBook(book);
		return new ResponseEntity<>(msg, HttpStatus.CREATED);
	}
	
	@GetMapping("/books")
	public ResponseEntity<List<Book>> getAllBooks() {
		List<Book> allBooks = bookService.getAllBooks();
		return new ResponseEntity<> (allBooks,HttpStatus.OK);
	}
	
	@PutMapping("/book")
	public ResponseEntity<String> updateBook(@RequestBody Book book) {
		String string = bookService.upsertBook(book);
		return new ResponseEntity<>(string, HttpStatus.OK);
	}
	
	@DeleteMapping("/book/{bookid}")
	public ResponseEntity<String> deleteBook(@PathVariable Integer bookid) {
		String deleteBook = bookService.deleteBook(bookid);
		return new ResponseEntity<> (deleteBook,HttpStatus.OK);
	}
}
