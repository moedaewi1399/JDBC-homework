package org.example.library.dao.impl;

import org.example.library.dao.LibraryDao;
import org.example.library.model.BorrowBook;
import org.example.library.util.DBConnection;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

import java.sql.SQLException;
import java.sql.Date;


public class LibraryDaoImpl implements LibraryDao {

    @Override
    public int borrowBook(BorrowBook borrowBook) {

        int result = 0;
        Connection conn= null;
        try {

            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            String sql1 = "INSERT INTO borrow_records(book_id,member_id,borrow_date) VALUES (?, ?, ?)";
            PreparedStatement pstmt1 = conn.prepareStatement(sql1);


            pstmt1.setInt(1, borrowBook.getBookId());
            pstmt1.setInt(2, borrowBook.getMemberId());
            pstmt1.setDate(3, borrowBook.getBorrowDate());
            pstmt1.executeUpdate();

            String sql2 = "UPDATE books SET available_copies = available_copies - 1 WHERE id = ?";
            PreparedStatement pstmt2 = conn.prepareStatement(sql2);
            pstmt2.setInt(1, borrowBook.getBookId());
            pstmt2.executeUpdate();

            conn.commit();
            result = 1;
        } catch (SQLException e) {
            if (conn != null) try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int returnBook(int borrowId, Date returnDate) {

        Connection con = null;

        int result =0;
        try{con= DBConnection.getConnection();
            con.setAutoCommit(false);

            String sql1="UPDATE borrow_records SET return_date = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(sql1);
            ps.setDate(1,returnDate);
            ps.setInt(2,borrowId);
            ps.executeUpdate();

            String sql2="UPDATE books SET available_copies = available_copies+1 WHERE id= ?";
            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setInt(1,borrowId);
            ps2.executeUpdate();


            con.commit();
            result=1;


        } catch (Exception e) {
            if(con != null) try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }



        return result;
    }
}
