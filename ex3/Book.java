package kh.cstad.homework.ex3;

import java.time.LocalDate;

public class Book {
    String code;
    String title;
    String author;
    LocalDate publishedAt;

    public Book() {
        this.code = "ISTAD-252";
        this.title = "Beta Test!!";
        this.author = "Jame bond";
        this.publishedAt = LocalDate.now();
    }

    public Book(String code, String title, String author, LocalDate publishedAt) {
        this.code = code;
        this.title = title;
        this.author = author;
        this.publishedAt = publishedAt;
    }
}
