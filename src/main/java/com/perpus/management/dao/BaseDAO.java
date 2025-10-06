package com.perpus.management.dao;

import java.util.List;
import java.util.Optional;

public interface BaseDAO<T, ID> {
    void save(T t);
    List<T> list();
    Optional<T> getById(ID id);
    void delete(ID id);
}
