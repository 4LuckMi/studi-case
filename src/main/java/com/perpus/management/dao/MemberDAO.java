package com.perpus.management.dao;

import com.perpus.management.model.Members;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.lang.reflect.Member;
import java.util.List;
import java.util.Optional;

public class MemberDAO implements BaseDAO<Members, Long> {
    private final EntityManager em;

    public MemberDAO(EntityManager em) {
        this.em = em;
    }

    @Override
    public void save(Members members) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        if (members.getId() == null) {em.persist(members);}
        else em.merge(members);
        tx.commit();
    }

    @Override
    public List<Members> list() {
        return em.createQuery("select m from Members m", Members.class).getResultList();
    }

    @Override
    public Optional<Members> getById(Long id) {
        return Optional.ofNullable(em.find(Members.class, id));
    }

    @Override
    public void delete(Long id) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Members m = em.find(Members.class, id);
        if (m != null) em.remove(m);
        tx.commit();
    }
}
