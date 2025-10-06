package com.perpus.management.dao;

import com.perpus.management.model.Members;
import com.perpus.management.model.Rentals;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;

public class RentDAO implements BaseDAO<Rentals, Long> {
    private final EntityManager em;

    public RentDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public void save(Rentals rentals) {
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        if (rentals.getId() == null) {em.persist(rentals);}
        else {em.merge(rentals);}
        transaction.commit();
    }

    @Override
    public List<Rentals> list() {
        return em.createQuery("SELECT r from Rentals r", Rentals.class).getResultList();
    }

    @Override
    public Optional<Rentals> getById(Long aLong) {
        return Optional.ofNullable(em.find(Rentals.class, aLong));
    }

    @Override
    public void delete(Long aLong) {

    }

    public List<Rentals> findBorrowedBooks() {
        return em.createQuery("SELECT r from Rentals r where r.return_date IS NULL ").getResultList();
    }


    public List<Rentals> findMemberBorrowedBooks() {
        return em.createQuery("select m.name, count(r.id) from Rentals r join r.member m where r.return_date is null group by m.name").getResultList();
    }
}
