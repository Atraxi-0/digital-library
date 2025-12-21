package com.atraxi.digital_library.repositories;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;

import com.atraxi.digital_library.TestDataUtil;
import com.atraxi.digital_library.domain.Author;
import com.atraxi.digital_library.domain.Book;

import jakarta.persistence.EntityManager;

import static org.assertj.core.api.Assertions.assertThat;



@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookRepositoryIntegrationTests {

    @Autowired
    private BookRepository underTest; 

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    public void testThatBookCanBeCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthorB();
        Book book = TestDataUtil.createTestBookB(author);
        book.setAuthor(author);
        book = underTest.save(book);
        Optional<Book> result = underTest.findById(book.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(book);
    }

    @Test
    public void testThatMultipleBooksCanBeCreatedAndRecalled() {
        Author authorA = TestDataUtil.createTestAuthorA();
        Author authorB = TestDataUtil.createTestAuthorB();
        authorRepository.save(authorB);

        Book bookA = TestDataUtil.createTestBookA(authorA);
        bookA = underTest.save(bookA);

        Book bookB = TestDataUtil.createTestBookB(authorA);
        bookB = underTest.save(bookB);
        Book bookC = TestDataUtil.createTestBookC(authorB);
        bookC = underTest.save(bookC);

        Iterable<Book> result = underTest.findAll();
        assertThat(result)
            .hasSize(3)
            .containsExactly(bookA, bookB, bookC);
    }

    @Test
    public void testThatBookCanBeUpdated() {
        Author author = TestDataUtil.createTestAuthorA();
        Book book = TestDataUtil.createTestBookA(author);
        book = underTest.save(book);
        book.setTitle("Updated Title");
        entityManager.flush();
        entityManager.clear();
        Optional<Book> result = underTest.findById(book.getIsbn());
        assertThat(result.get().getTitle()).isEqualTo("Updated Title");
        author = TestDataUtil.createTestAuthorB();
        result.get().setAuthor(author);
        entityManager.flush();
        entityManager.clear();
        result = underTest.findById(book.getIsbn());
        assertThat(result.get().getAuthor().getName()).isEqualTo(author.getName());
    }

    @Test 
    public void testThatBookCanBeDeleted() {
        Author author = TestDataUtil.createTestAuthorA();
        Book bookA = TestDataUtil.createTestBookA(author);
        bookA = underTest.save(bookA);
        Book bookB = TestDataUtil.createTestBookB(author);
        bookB = underTest.save(bookB);
        entityManager.flush();
        entityManager.clear();
        underTest.deleteById(bookA.getIsbn());
        Optional<Book> result = underTest.findById(bookA.getIsbn());
        assertThat(result).isNotPresent();
        result = underTest.findById(bookB.getIsbn());
        assertThat(result).isPresent();
    }
}
