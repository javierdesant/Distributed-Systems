package com.javierdesant.sheet1.publications;

import java.io.Serializable;
import java.util.regex.Pattern;

public class ISBN implements Serializable {
    private static final Pattern ISBN_PATTERN = Pattern.compile("^(?:ISBN(?:-13)?:?)?(?=[0-9]{13}$|(?=(?:[0-9]+-){4})[-0-9]{17}$)97[89]-?[0-9]{1,5}[- ]?[0-9]+-?[0-9]+-?[0-9]$");
    private final String isbn;

    public ISBN(String isbn) {
        if (!isValidISBN(isbn)) {
            throw new IllegalArgumentException("The provided ISBN is not valid: " + isbn);
        }
        this.isbn = isbn;
    }

    public static boolean isValidISBN(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            return false;
        }
        return ISBN_PATTERN.matcher(isbn).matches();
    }

    public String getValue() {
        return this.isbn;
    }

    @Override
    public String toString() {
        return this.getValue();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ISBN other = (ISBN) obj;
        return isbn.equals(other.isbn);
    }
}