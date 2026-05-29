package com.codegnan;

interface LibraryOperations {

    void addBook(Book book);

    void issueBook(int id);

    void returnBook(int id);

    void displayBooks();
}
