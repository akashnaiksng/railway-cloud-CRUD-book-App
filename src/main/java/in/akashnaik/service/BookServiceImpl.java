package in.akashnaik.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.akashnaik.entity.Book;
import in.akashnaik.repo.BookRepository;
@Service
public class BookServiceImpl implements BookService{
	private BookRepository bookRepository;
	@Autowired
	public BookServiceImpl(BookRepository bookRepository) {
		super();
		this.bookRepository = bookRepository;
	}

	@Override
	public String upsertBook(Book book) {
		// TODO Auto-generated method stub
		Integer bookId = book.getId();
		bookRepository.save(book);
		//System.out.println("after="+book.getId());
		if (bookId == null) {
			return "Record Inserted";
		}
		else {
			return "Record Updated";
		}
	}

	@Override
	public List<Book> getAllBooks() {
		// TODO Auto-generated method stub
		List<Book> list = bookRepository.findAll();
		return list;
	}

	@Override
	public String deleteBook(Integer bookId) {
		// TODO Auto-generated method stub
		bookRepository.deleteById(bookId);
		return "Record Deleted";
	}

}
