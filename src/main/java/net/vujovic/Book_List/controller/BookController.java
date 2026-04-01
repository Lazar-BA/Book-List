package net.vujovic.Book_List.controller;

import net.vujovic.Book_List.entity.Book;
import net.vujovic.Book_List.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Book> implementBook(@RequestBody Book book){
        return new ResponseEntity<Book>(bookService.addNewBook(book), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Book> returnAvailableBooks(){
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> returnBookById(@PathVariable long id){
        return new ResponseEntity<Book>(bookService.getBookById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable long id,@RequestBody Book book){
        return new ResponseEntity<Book>(bookService.updateBook(id, book), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable long id){
        bookService.delBookById(id);
        return new ResponseEntity<String>("Successfully deleted!", HttpStatus.OK);
    }

}
