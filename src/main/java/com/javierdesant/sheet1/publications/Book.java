package com.javierdesant.sheet1.publications;


import com.javierdesant.sheet2.displays.Display;

public class Book extends Publication implements Display {
    private static final ISBN DEFAULT_ISBN = new ISBN("978-3-16-148410-0");

    private final String author;
    private final ISBN isbn;

    public Book(String title, String language, float price, String author, String isbn) {
        super(title, language, price);

        this.author = author;
        assert ISBN.isValidISBN(isbn) : "The provided ISBN is not valid: " + isbn;
        ISBN tempIsbn = DEFAULT_ISBN;
        try {
            tempIsbn = new ISBN(isbn);
        } catch (Exception e) {
            System.out.println("Invalid ISBN for " + title + ", using default");
        }
        this.isbn = tempIsbn;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" %s %s", author, isbn);
    }
}
