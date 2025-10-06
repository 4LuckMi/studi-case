package com.perpus.management.service;

import com.perpus.management.dao.BookDAO;
import com.perpus.management.dao.MemberDAO;
import com.perpus.management.dao.RentDAO;
import com.perpus.management.model.Book;

import java.util.List;

public class ReportService {
    private final BookDAO bookDAO;
    private final MemberDAO memberDAO;
    private final RentDAO rentDAO;

    public ReportService(BookDAO bookDAO, MemberDAO memberDAO, RentDAO rentDAO) {
        this.bookDAO = bookDAO;
        this.memberDAO = memberDAO;
        this.rentDAO = rentDAO;
    }

    public void showStockReport() {
        List<Book> books = bookDAO.list();
        System.out.println("==== Books Stock Report ===");
        books.forEach(System.out::println);
    }

    public void showBookBorrow() {
        System.out.println("==== Book Borrow Report ===");
        rentDAO.findBorrowedBooks().forEach(System.out::println);
    }

    public void countMemberBorrow() {
        System.out.println("==== Count Member Borrow Report ===");
        rentDAO.findMemberBorrowedBooks().forEach(System.out::println);
    }


}
