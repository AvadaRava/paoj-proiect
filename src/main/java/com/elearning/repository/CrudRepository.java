package com.elearning.repository;

import java.util.List;

public interface CrudRepository<T> {
    void create(T entity);
    List<T> readAll();
    void update(T entity);
    void delete(int id);
}