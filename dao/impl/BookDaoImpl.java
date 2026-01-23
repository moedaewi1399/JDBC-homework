package org.example.library.dao.impl;

import org.example.library.util.DBConnection;
import org.example.library.dao.BookDao;
import org.example.library.model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {
    @Override
    public int addBook(Book book) {
    String sql="INSERT INTO books(title,author,available_copies) VALUES(?,?,?)";
    try(Connection con =DBConnection.getConnection();
        PreparedStatement ps= con.prepareStatement(sql)){
        ps.setString(1,book.getTitle());
        ps.setString(2, book.getAuthor());
        ps.setInt(3,book.getAvailable_copies());

         ps.executeUpdate();

        System.out.println("Book is added successfully!!");
    } catch (Exception e) {
        e.printStackTrace();
    }

    return 0;
    }

    @Override
    public int updateBook(Integer id, Book book) {
        String sql="update books set title=?, author=?,available_copies=? where id=?";
        try(Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3,book.getAvailable_copies());
            ps.setInt(4,id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<Book> getBookList() {
        List<Book> bookList = new ArrayList<>();
        String sql="Select * From books";
        try(Connection con=DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs= st.executeQuery(sql)){
            while(rs.next()){
                 bookList.add(new Book(
                    rs.getInt("id"),rs.getString("title"),rs.getString("author"),rs.getInt("available_copies")));
            }



        } catch (Exception e) {
            e.printStackTrace();
        }
        return bookList;
    }
}
