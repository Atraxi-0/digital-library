package com.atraxi.digital_library.dao;

import java.util.List;
import java.util.Optional;

import com.atraxi.digital_library.domain.Book;

public interface BookDao {
    void create(Book book);

    Optional<Book> findOne(String isbn);

    List<Book> find();

    void update(String isbn, Book book);

    void delete(String isbn);
}
