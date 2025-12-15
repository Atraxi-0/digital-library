// package com.atraxi.digital_library.repositories;

// import com.atraxi.digital_library.TestDataUtil;
// import com.atraxi.digital_library.domain.Author;

// import java.util.List;
// import java.util.Optional;

// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.test.context.SpringBootTest;
// import org.springframework.test.annotation.DirtiesContext;

// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.assertj.core.api.Assertions.assertThat;
// import static org.junit.jupiter.api.Assertions.assertEquals;


// @SpringBootTest
// @DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
// public class AuthorDaoImplIntegrationTest {

//     @Autowired
//     private AuthorDaoImpl underTest;

//     @Test
//     public void testThatAuthorCanBeCreatedAndFound() {
//         Author  author = TestDataUtil.createTestAuthorA();
//         underTest.create(author);
//         Optional<Author> result = underTest.findById(author.getId());
//         assertTrue(result.isPresent());
//         assertEquals(author.getName(), result.get().getName());
//     }

//     @Test
//     public void testThatMultipleAuthorsCanBeCreatedAndRecalled() {
//         Author authorA = TestDataUtil.createTestAuthorA();
//         underTest.create(authorA);
//         Author authorB = TestDataUtil.createTestAuthorB();
//         underTest.create(authorB);
//         Author authorC = TestDataUtil.createTestAuthorC();
//         underTest.create(authorC);

//         List<Author> result = underTest.find();
//         assertThat(result)
//             .hasSize(3)
//             .containsExactly(authorA, authorB, authorC);   
//     }
    
//     @Test
//     public void testThatAuthorCanBeUpdated() {
//         Author author = TestDataUtil.createTestAuthorA();
//         underTest.create(author);

//         Author updatedAuthor = Author.builder()
//             .id(author.getId())
//             .name("John Snow")
//             .age(18)
//             .build();

//         underTest.update(author.getId(), updatedAuthor);

//         Optional<Author> result = underTest.findById(author.getId());
//         assertTrue(result.isPresent());
//         assertEquals("John Snow", result.get().getName());
//         assertEquals(18, result.get().getAge());
//     }

//     @Test
//     public void testThatAuthorCanBeDeleted() {
//         Author author = TestDataUtil.createTestAuthorA();
//         underTest.create(author);
//         underTest.delete(author.getId());
//         Optional<Author> result = underTest.findById(author.getId());
//         assertThat(result).isNotPresent();
//     }
// }
  