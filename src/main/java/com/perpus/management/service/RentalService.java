package com.perpus.management.service;

import com.perpus.management.dao.BookDAO;
import com.perpus.management.dao.MemberDAO;
import com.perpus.management.dao.RentDAO;
import com.perpus.management.model.Book;
import com.perpus.management.model.Rentals;
import jakarta.persistence.EntityNotFoundException;

import java.lang.reflect.Member;
import java.time.LocalDateTime;
import java.util.List;

public class RentalService {
    private final RentDAO rentDAO;
    private final BookDAO bookDAO;
    private final MemberDAO memberDAO;

    public RentalService(RentDAO rentDAO, BookDAO bookDAO, MemberDAO memberDAO) {
        this.rentDAO = rentDAO;
        this.bookDAO = bookDAO;
        this.memberDAO = memberDAO;
    }

    public void rentBook(Long memberId, Long bookID) {


        var book = bookDAO.getById(bookID).orElseThrow(() -> new EntityNotFoundException("Book Not Found"));
        var member = memberDAO.getById(memberId).orElseThrow(() -> new EntityNotFoundException("Member Not Found"));

        if (book.getStock() < 0) {
            System.out.println("Book Stock Not Enough");
        }
        book.setStock(book.getStock() - 1);
        bookDAO.save(book);

        Rentals rentals = new Rentals();
        rentals.setMember(member);
        rentals.setBooks(book);
        rentals.setRent_date(LocalDateTime.now());
        rentDAO.save(rentals);
//
//        Rentals rent = Rentals.builder()
//                .books(book)
//                .member(member)
//                .rent_date(LocalDateTime.now())
//                .build();
//        rentDAO.save(rent);
    }

    public void returnBook(Long rentID) {
        var rental = rentDAO.getById(rentID).orElseThrow(() -> new EntityNotFoundException("Rent Not Found"));
        rental.setReturn_date(LocalDateTime.now());
        rentDAO.save(rental);

        var book = rental.getBooks();
        book.setStock(book.getStock() + 1);
        bookDAO.save(book);
    }

    public List<Rentals> getAllRentals() {
        return rentDAO.list();
    }
}
