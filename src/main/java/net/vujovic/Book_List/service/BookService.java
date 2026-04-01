package net.vujovic.Book_List.service;

import net.vujovic.Book_List.entity.Book;

import java.util.List;

public interface BookService {
    Book addNewBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(long id);
    Book updateBook(long id, Book book);
    void delBookById(long id);
}
