package com.atraxi.digital_library.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.atraxi.digital_library.domain.Book;

@Repository
public interface BookRepository extends CrudRepository<Book, String> {
    
}
