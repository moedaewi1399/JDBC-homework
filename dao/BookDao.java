package org.example.library.dao;

import org.example.library.model.Book;

import java.util.List;

public interface BookDao {
    int addBook(Book book);

    int updateBook(Integer id,Book book);

    List<Book> getBookList();
}
