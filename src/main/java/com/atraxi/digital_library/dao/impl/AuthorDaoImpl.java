package com.atraxi.digital_library.dao.impl;

import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;


import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.atraxi.digital_library.dao.AuthorDao;
import com.atraxi.digital_library.domain.Author;

@Component
public class AuthorDaoImpl implements AuthorDao {

    public static class AuthorRowMapper implements RowMapper<Author> {
        @Override
        public Author mapRow(ResultSet rs, int rowNum) throws java.sql.SQLException {
            return Author.builder()
                    .id(rs.getLong("id"))
                    .name(rs.getString("name"))
                    .age(rs.getInt("age"))
                    .build();
        }
    }

    private final JdbcTemplate jdbcTemplate;

    public AuthorDaoImpl(final JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void create(Author author) {
        jdbcTemplate.update(
            "INSERT INTO authors (id, name, age) VALUES (?, ?, ?)",
            author.getId(),
            author.getName(),
            author.getAge()
        );
    } 

    @Override
    public Optional<Author> findById(Long id) {
        List<Author> results = jdbcTemplate.query(
            "SELECT id, name, age FROM authors WHERE id = ? LIMIT 1",
            new AuthorRowMapper(),
            id
        );
        return results.stream().findFirst();
    }

    @Override
    public List<Author> find(){
        return jdbcTemplate.query(
            "SELECT id, name, age FROM authors",
            new AuthorRowMapper()
        );
    }

    @Override
    public void update(Long id, Author author) {
        jdbcTemplate.update(
            "UPDATE authors SET name = ?, age = ? WHERE id = ?",
            author.getName(),
            author.getAge(),
            id
        );
        System.out.println("Updating author: " + author);
    }

    @Override
    public void delete(Long id) {
        jdbcTemplate.update(
            "DELETE FROM authors WHERE id=?",
            id
        );
        System.out.println("Deleted Author with id = " + id);
    }

}
