package com.codegnan;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        Admin admin = new Admin("Teja");

        User user = new User("Ram");

        // Runtime Polymorphism
        Person p1 = admin;
        Person p2 = user;

        p1.role();
        p2.role();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Remove Book");
            System.out.println("7. Total Books");
            System.out.println("8. Exit");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter Book ID : ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Book Name : ");
                        String name = sc.nextLine();

                        System.out.print("Enter Author Name : ");
                        String author = sc.nextLine();

                        Book book = new Book(id, name, author);

                        library.addBook(book);

                    } catch (Exception e) {

                        System.out.println("Invalid Input!");
                    }

                    break;

                case 2:

                    library.displayBooks();

                    break;

                case 3:

                    System.out.print("Enter Book ID : ");

                    int searchId = sc.nextInt();

                    library.searchBook(searchId);

                    break;

                case 4:

                    System.out.print("Enter Book ID : ");

                    int issueId = sc.nextInt();

                    library.issueBook(issueId);

                    break;

                case 5:

                    System.out.print("Enter Book ID : ");

                    int returnId = sc.nextInt();

                    library.returnBook(returnId);

                    break;

                case 6:

                    System.out.print("Enter Book ID : ");

                    int removeId = sc.nextInt();

                    library.removeBook(removeId);

                    break;

                case 7:

                    System.out.println("Total Books : " + Book.count);

                    break;

                case 8:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
