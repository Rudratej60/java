package com.codegnan;

import java.util.ArrayList;

class Library implements LibraryOperations {

    ArrayList<Book> books = new ArrayList<>();

    // Add Book
    @Override
    public void addBook(Book book) {

        books.add(book);

        System.out.println("Book Added Successfully!");
    }

    // Display Books
    @Override
    public void displayBooks() {

        if (books.isEmpty()) {

            System.out.println("No Books Available");
            return;
        }

        for (Book b : books) {
            b.display();
        }
    }

    // Issue Book
    @Override
    public void issueBook(int id) {

        try {

            for (Book b : books) {

                if (b.getBookId() == id) {

                    if (!b.isIssued()) {

                        b.setIssued(true);

                        System.out.println("Book Issued Successfully!");

                    } else {

                        System.out.println("Book Already Issued!");
                    }

                    return;
                }
            }

            throw new Exception("Book Not Found!");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // Return Book
    @Override
    public void returnBook(int id) {

        try {

            for (Book b : books) {

                if (b.getBookId() == id) {

                    if (b.isIssued()) {

                        b.setIssued(false);

                        System.out.println("Book Returned Successfully!");

                    } else {

                        System.out.println("Book Was Not Issued!");
                    }

                    return;
                }
            }

            throw new Exception("Book Not Found!");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // Search Book
    public void searchBook(int id) {

        boolean found = false;

        for (Book b : books) {

            if (b.getBookId() == id) {

                b.display();

                found = true;
            }
        }

        if (!found) {

            System.out.println("Book Not Found!");
        }
    }

    // Remove Book
    public void removeBook(int id) {

        Book removeBook = null;

        for (Book b : books) {

            if (b.getBookId() == id) {

                removeBook = b;
            }
        }

        if (removeBook != null) {

            books.remove(removeBook);

            System.out.println("Book Removed Successfully!");

        } else {

            System.out.println("Book Not Found!");
        }
    }
}
