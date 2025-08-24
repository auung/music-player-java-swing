package main.java.db;

import java.sql.ResultSet;

public interface DAO<E> {
    int insertOne(E e);
    E getOne(String v);
    E getOne(int i);
    E[] getAll();
    E[] getAll(int i);
    E parseResultSet(ResultSet rs);
}
