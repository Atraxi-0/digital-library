package com.atraxi.digital_library.repositories;

import com.atraxi.digital_library.TestDataUtil;
import com.atraxi.digital_library.domain.Author;

import jakarta.persistence.EntityManager;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;


@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class AuthorRepositoryIntegrationTests {

    @Autowired
    private AuthorRepository underTest;

    @Autowired
    private EntityManager entityManager;

    @Test
    public void testThatAuthorCanBeCreatedAndFound() {
        Author  author = TestDataUtil.createTestAuthorA();
        underTest.save(author);
        Optional<Author> result = underTest.findById(author.getId());
        assertTrue(result.isPresent());
        assertEquals(author.getName(), result.get().getName());
    }

    @Test
    public void testThatMultipleAuthorsCanBeCreatedAndRecalled() {
        Author authorA = TestDataUtil.createTestAuthorA();
        underTest.save(authorA);
        Author authorB = TestDataUtil.createTestAuthorB();
        underTest.save(authorB);
        Author authorC = TestDataUtil.createTestAuthorC();
        underTest.save(authorC);
        Iterable<Author> result = underTest.findAll();
        assertThat(result)
            .hasSize(3)
            .containsExactly(authorA, authorB, authorC);   
    }
    
    @Test
    public void testThatAuthorCanBeUpdated() {
        Author author = TestDataUtil.createTestAuthorA();
        author = underTest.save(author);
        author.setName("Updated Name");
        author.setAge(100);
        entityManager.flush();
        entityManager.clear();
        Optional<Author> result = underTest.findById(author.getId());
        assertEquals("Updated Name", result.get().getName());
        assertEquals(100, result.get().getAge());
    }
    @Test
    public void testThatAuthorCanBeDeleted() {
        Author author = TestDataUtil.createTestAuthorA();
        author = underTest.save(author);
        entityManager.flush();
        entityManager.clear();
        underTest.deleteById(author.getId());
        Optional<Author> result = underTest.findById(author.getId());
        assertThat(result).isNotPresent();
    }
}
   