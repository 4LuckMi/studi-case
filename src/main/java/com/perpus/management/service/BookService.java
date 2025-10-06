package com.perpus.management.service;

import com.perpus.management.dao.BookDAO;
import com.perpus.management.model.Book;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

public class BookService {
    private final BookDAO bookDAO;

    public BookService(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    public void addAndUpdateBook(Book book) {
        if(book.getStock() < 0 ) throw new EntityNotFoundException("Book Stock Not Enough");
        bookDAO.save(book);
    }

    public Book findById(Long id) {
        return bookDAO.getById(id).orElseThrow(()-> new EntityNotFoundException("Book with id: " + id + " not found"));
    }

    public List<Book> findAll() {return bookDAO.list();}

    public void deleteById(Long id) {bookDAO.delete(id);}

//    public void updateBook(Book book) {
//        if(book.getStock() < 0) throw new EntityNotFoundException("Book Stock Not Enough");
//        bookDAO.save(book);
//        }
}
