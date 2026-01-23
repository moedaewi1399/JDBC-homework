package org.example.library.dao;

import org.example.library.model.BorrowBook;

import java.sql.Date;

public interface LibraryDao {
    int borrowBook(BorrowBook borrowBook);
    int returnBook(int borrowId, Date returnDate);
}
