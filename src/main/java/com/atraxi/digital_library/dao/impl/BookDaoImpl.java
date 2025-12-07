package com.atraxi.digital_library.dao.impl;

import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.atraxi.digital_library.dao.BookDao;
import com.atraxi.digital_library.domain.Book;

@Component
public class BookDaoImpl implements BookDao{

    private final JdbcTemplate JdbcTemplate;
    
    public BookDaoImpl(final JdbcTemplate JdbcTemplate) {
        this.JdbcTemplate = JdbcTemplate;
    }

    @Override
    public void create(Book book) {

        JdbcTemplate.update(
            "INSERT INTO books (isbn, title, author_id) VALUES (?, ?, ?)",
            book.getIsbn(),
            book.getTitle(),
            book.getAuthorId()
        );
    }

    @Override
    public Optional<Book> findOne(String isbn) {
        List<Book> results = JdbcTemplate.query(
            "SELECT isbn, title, author_id FROM books WHERE isbn = ? LIMIT 1",
            new BookRowMapper(),
            isbn
        );
        return results.stream().findFirst();
    }

    public static class BookRowMapper implements RowMapper<Book> {
        @Override
        public Book mapRow(ResultSet rs, int rowNum) throws java.sql.SQLException {
            return Book.builder()
                    .isbn(rs.getString("isbn"))
                    .title(rs.getString("title"))
                    .authorId(rs.getLong("author_id"))
                    .build();
        }
    }

    @Override
    public List<Book> find() {
        return JdbcTemplate.query(
            "SELECT isbn, title, author_id FROM books",
            new BookRowMapper()
        );
    }

    @Override
    public void update(String isbn, Book book) {
        JdbcTemplate.update(
            "UPDATE books SET title = ?, author_id = ? WHERE isbn = ?",
            book.getTitle(),
            book.getAuthorId(),
            isbn
        );
    }

    @Override
    public void delete(String isbn) {
        JdbcTemplate.update(
            "DELETE FROM books WHERE isbn = ?",
            isbn
        );
        System.out.println("Deleted book with ISBN: " + isbn);
    }
}
