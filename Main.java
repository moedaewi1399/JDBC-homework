package org.example.library;

import org.example.library.dao.BookDao;
import org.example.library.dao.LibraryDao;
import org.example.library.dao.MemberDao;
import org.example.library.dao.impl.BookDaoImpl;
import org.example.library.dao.impl.LibraryDaoImpl;
import org.example.library.dao.impl.MemberDaoImpl;
import org.example.library.model.Book;
import org.example.library.model.BorrowBook;
import org.example.library.model.Member;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

        public static void main(String[] args) {

            BookDao bookDao = new BookDaoImpl();
            MemberDao memberDao = new MemberDaoImpl();
            Scanner sc = new Scanner(System.in);

            while(true) {
                System.out.println("\n 1.Book 2.Member 3.Borrow/Return");
                int select= sc.nextInt();
                switch(select){
                    case 1:
                        // Book Section
                        System.out.println("\n 1.Add 2.Update 3.Book List");
                        int choice1 = sc.nextInt();
                        sc.nextLine();
                        switch (choice1) {
                            case 1:

                                System.out.println("Enter Book Name");
                                String title = sc.nextLine();
                                System.out.println("Enter Author Name");
                                String author = sc.nextLine();
                                System.out.println("Enter number of copies");
                                int available_copies = sc.nextInt();
                                sc.nextLine();

                                Book book = new Book(title, author, available_copies);
                                bookDao.addBook(book);
                                break;
                            case 2:

                                System.out.println("Enter Book ID");
                                int id = Integer.parseInt(sc.nextLine());

                                System.out.println("Correct Title : ");
                                String update_title = sc.nextLine();
                                System.out.println("Correct Author : ");
                                String update_author = sc.nextLine();
                                System.out.println("Correct No.of Copies : ");
                                int update_available_copies = sc.nextInt();
                                sc.nextLine();
                                Book updateBook = new Book(update_title, update_author, update_available_copies);
                                bookDao.updateBook(id, updateBook);
                                break;
                            case 3:
                                bookDao.getBookList().forEach(b -> System.out.println("ID : " + b.getId() + ", Title :" + b.getTitle() + " , Author : " + b.getAuthor() + ", Available Copies : " + b.getAvailable_copies()));
                                break;
                            default:
                                System.out.println("Invalid Choice");

                        }

                        break;
                    case 2:
                        //Member Section
                        System.out.println("\n 1.Add 2.Update 3.Member List");
                        int member_choice = sc.nextInt();
                        sc.nextLine();
                        switch (member_choice) {
                            case 1:


                                System.out.println("Enter  Name");
                                String member_name = sc.nextLine();
                                System.out.println("Enter  Email");
                                String member_email = sc.nextLine();
                                Member member = new Member(member_name, member_email);
                                memberDao.addMember(member);
                                break;
                            case 2:
                                System.out.println("Enter member ID");
                                int id = Integer.parseInt(sc.nextLine());
                                System.out.println("Correct Name : ");
                                String update_name = sc.nextLine();
                                System.out.println("Correct Email : ");
                                String update_email = sc.nextLine();

                                Member updateMember = new Member(update_name, update_email);
                                memberDao.updateMember(id, updateMember);
                                break;
                            case 3:
                                memberDao.getMemberList().forEach(m -> System.out.println("Name : " + m.getName() + ", Email : " + m.getEmail()));
                                break;
                            default:
                                System.out.println("Invalid Choice");

                        }

                        break;
                    case 3:
                        //Library Section
                        LibraryDao libraryDao = new LibraryDaoImpl();
                        System.out.println("\n 1. BorrowBook 2. ReturnBook");
                        int choice = sc.nextInt();

                        switch (choice) {
                            case 1:

                                System.out.println("Enter book_id");
                                int bookId = sc.nextInt();
                                System.out.println("Enter member_id");
                                int memberId = sc.nextInt();
                                BorrowBook borrow = new BorrowBook(bookId, memberId, Date.valueOf(LocalDate.now()));
                                libraryDao.borrowBook(borrow);
                                break;
                            case 2:
                                System.out.println("Enter borrowBook_id");
                                int borrowBookId = sc.nextInt();
                                libraryDao.returnBook(borrowBookId, Date.valueOf(LocalDate.now()));
                                break;
                            default:
                                System.out.println("Invalid Choice");
                        }
                        break;
                    default:
                        System.out.println("Invalid!!!");
                }

            }

        }



}

