package com.atraxi.digital_library.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.atraxi.digital_library.domain.Author;

@Repository
public interface AuthorRepository extends CrudRepository<Author, Long> {

}
 