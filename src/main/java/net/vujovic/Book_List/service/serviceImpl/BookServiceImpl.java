package net.vujovic.Book_List.service.serviceImpl;

import net.vujovic.Book_List.entity.Book;
import net.vujovic.Book_List.exception.BookNotFoundException;
import net.vujovic.Book_List.repository.BookRepo;
import net.vujovic.Book_List.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private BookRepo bookRepo;

    public BookServiceImpl(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    @Override
    public Book addNewBook(Book book) {
        return bookRepo.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    @Override
    public Book getBookById(long id) {
        return bookRepo.findById(id).orElseThrow(()->new BookNotFoundException("Book","id",id));
    }

    @Override
    public Book updateBook(long id, Book book) {
        Book excistingBook=bookRepo.findById(id).orElseThrow(()-> new BookNotFoundException("Book","id",id));

        excistingBook.setAuthor(book.getAuthor());
        excistingBook.setTitle(book.getTitle());
        excistingBook.setYear(book.getYear());
        excistingBook.setGenre(book.getGenre());

        bookRepo.save(book);

        return excistingBook;
    }

    @Override
    public void delBookById(long id) {
        bookRepo.deleteById(id);
    }

}
