package com.atraxi.digital_library.dao;

import java.util.List;
import java.util.Optional;

import com.atraxi.digital_library.domain.Author;

public interface AuthorDao {

    void create(Author author);

    Optional<Author> findById(Long id);

    List<Author> find();
    
    void update(Long id, Author author);

    void delete(Long id);
}
