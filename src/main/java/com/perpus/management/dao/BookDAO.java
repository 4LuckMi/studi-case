package com.perpus.management.dao;

import com.perpus.management.model.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;

public class BookDAO implements BaseDAO<Book, Long>{
    private final EntityManager em;

    public BookDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public void save(Book book) {
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            if(book.getId()==null){
                em.persist(book);
            } else {
                em.merge(book);
            }
            tx.commit();
        } catch(Exception e){
            if(tx!=null) tx.rollback();
            throw e;
        }
    }

    @Override
    public List<Book> list() {
        return em.createQuery("Select b from Book b", Book.class).getResultList();
    }

    @Override
    public Optional<Book> getById(Long id) {
        return Optional.ofNullable(em.find(Book.class, id));
    }

    @Override
    public void delete(Long aLong) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        try {
            Book book = em.find(Book.class, aLong);
            em.remove(book);
            tx.commit();
        } catch(Exception e){
            if(tx!=null) tx.rollback();
        }
    }
}
