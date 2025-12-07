package com.atraxi.digital_library.dao.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import com.atraxi.digital_library.TestDataUtil;
import com.atraxi.digital_library.domain.Book;

import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.eq;

@ExtendWith(MockitoExtension.class)
public class BookDaoImplTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private BookDaoImpl underTest;

    @Test
    public void testCreateBook() {
        Book book = TestDataUtil.createTestBookA();

        underTest.create(book);

        verify(jdbcTemplate).update(eq("INSERT INTO books (isbn, title, author_id) VALUES (?, ?, ?)"),
                eq("1234567890"),
                eq("Tempest"),
                eq(1L));
    }

    @Test
    public void testFindOneBook() {
        underTest.findOne("1234567890");
        verify(jdbcTemplate).query(
                eq("SELECT isbn, title, author_id FROM books WHERE isbn = ? LIMIT 1"),
                ArgumentMatchers.<BookDaoImpl.BookRowMapper>any(),
                eq("1234567890")
        );
    }

    @Test
    public void testThatFindAllGeneratesCorrectSql() {
        underTest.find();
        verify(jdbcTemplate).query(
            eq("SELECT isbn, title, author_id FROM books"),
            ArgumentMatchers.<BookDaoImpl.BookRowMapper>any() 
        );
    }   

    @Test
    public void testThatUpdateGeneratesCorrectSql() {
        Book book = TestDataUtil.createTestBookA();
        underTest.update(book.getIsbn(), book);
        verify(jdbcTemplate).update(eq("UPDATE books SET title = ?, author_id = ? WHERE isbn = ?"),
            eq("Tempest"), eq(1L), eq("1234567890")
        );
    }

    @Test
    public void testThatDeleteGeneratesCorrectSql() {
        underTest.delete("1234567890");
        verify(jdbcTemplate).update(eq("DELETE FROM books WHERE isbn = ?"),
            eq("1234567890")
        );
    }
}
