package com.codegnan;
class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean issued;

    static int count = 0;

    final String libraryName = "CITY LIBRARY";

    public Book(int bookId, String bookName, String author) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.issued = false;

        count++;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public void display() {

        System.out.println("----------------------------");
        System.out.println("Library : " + libraryName);
        System.out.println("Book ID : " + bookId);
        System.out.println("Book Name : " + bookName);
        System.out.println("Author : " + author);
        System.out.println("Issued : " + issued);
    }
}