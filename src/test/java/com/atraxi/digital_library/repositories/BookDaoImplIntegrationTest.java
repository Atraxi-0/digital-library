// package com.atraxi.digital_library.repositories;

// import java.util.Optional;

// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.test.context.SpringBootTest;
// import org.springframework.test.annotation.DirtiesContext;

// import com.atraxi.digital_library.TestDataUtil;
// import com.atraxi.digital_library.dao.AuthorDao;
// import com.atraxi.digital_library.domain.Author;
// import com.atraxi.digital_library.domain.Book;

// import static org.assertj.core.api.Assertions.assertThat;



// @SpringBootTest
// @DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
// public class BookDaoImplIntegrationTest {

//     private AuthorDao authorDao;
//     private BookDaoImpl underTest; 

//     @Autowired
//     public BookDaoImplIntegrationTest(BookDaoImpl underTest, AuthorDao authorDao) {
//         this.underTest = underTest;
//         this.authorDao = authorDao;
//     }

//     @Test
//     public void testThatBookCanBeCreatedAndRecalled() {
//         Author author = TestDataUtil.createTestAuthorA();
//         authorDao.create(author);
//         Book book = TestDataUtil.createTestBookA();
//         book.setAuthorId(author.getId());
//         underTest.create(book);
//         Optional<Book> result = underTest.findOne(book.getIsbn());
//         assertThat(result).isPresent();
//         assertThat(result.get()).isEqualTo(book);
//     }

//     @Test
//     public void testThatMultipleBooksCanBeCreatedAndRecalled() {
//         Author author = TestDataUtil.createTestAuthorA();
//         authorDao.create(author);

//         Book bookA = TestDataUtil.createTestBookA();
//         bookA.setAuthorId(author.getId());
//         underTest.create(bookA);

//         Book bookB = TestDataUtil.createTestBookB();
//         bookB.setAuthorId(author.getId());
//         underTest.create(bookB);

//         Book bookC = TestDataUtil.createTestBookC();
//         bookC.setAuthorId(author.getId());
//         underTest.create(bookC);

//         var result = underTest.find();
//         assertThat(result)
//             .hasSize(3)
//             .containsExactly(bookA, bookB, bookC);
//     }

//     @Test
//     public void testThatBookCanBeUpdated() {
//         Author author = TestDataUtil.createTestAuthorA();
//         authorDao.create(author);
//         Book book = TestDataUtil.createTestBookA();
//         book.setAuthorId(author.getId());
//         underTest.create(book);

//         Book updatedBook = Book.builder()
//             .isbn(book.getIsbn())
//             .title("The Tempest - Updated Edition")
//             .authorId(author.getId())
//             .build();

//         underTest.update(book.getIsbn(), updatedBook);

//         Optional<Book> result = underTest.findOne(book.getIsbn());
//         assertThat(result).isPresent();
//         assertThat(result.get()).isEqualTo(updatedBook);
//     }

//     @Test 
//     public void testThatBookCanBeDeleted() {
//         Author author = TestDataUtil.createTestAuthorA();
//         authorDao.create(author);
//         Book book = TestDataUtil.createTestBookA();
//         book.setAuthorId(author.getId());
//         underTest.create(book);
//         underTest.delete(book.getIsbn());
//         Optional<Book> result = underTest.findOne(book.getIsbn());
//         assertThat(result).isNotPresent();
//     }
// }
