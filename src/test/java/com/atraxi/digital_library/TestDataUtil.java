package com.atraxi.digital_library;

import com.atraxi.digital_library.domain.Author;
import com.atraxi.digital_library.domain.Book;

public final class TestDataUtil {
    private TestDataUtil() {
    }

    public static Author createTestAuthorA() {
        return Author.builder()
                .name("John Doe")
                .age(43)
                .build();
    }
    public static Author createTestAuthorB() {
        return Author.builder()
                .name("Rose Jane")
                .age(25)
                .build();
    }
    public static Author createTestAuthorC() {
        return Author.builder()
                .name("Jason marley")
                .age(45)
                .build();
    }

    public static Book createTestBookA(final Author author) {
        return Book.builder()
                .isbn("1234567890")
                .title("Tempest")
                .author(author)
                .build();
    }
    public static Book createTestBookB(final Author author) {
        return Book.builder()
                .isbn("14343242")
                .title("Storm")
                .author(author)
                .build();
    }
    public static Book createTestBookC(final Author author) {
        return Book.builder()
                .isbn("453452342")
                .title("Qumilonimbus")
                .author(author)
                .build();
    }

}
