package org.techhub.Dashboard;

import java.util.Scanner;

import org.techhub.model.BookHistoryModel;
import org.techhub.model.BookModel;
import org.techhub.model.IssueBookModel;
import org.techhub.model.ReserveBookModel;

import org.techhub.service.BookHistoryService;
import org.techhub.service.BookHistoryServiceImpl;
import org.techhub.service.BookService;
import org.techhub.service.BookServiceImpl;
import org.techhub.service.IssueBookService;
import org.techhub.service.IssueBookServiceImpl;
import org.techhub.service.ReserveBookService;
import org.techhub.service.ReserveBookServiceImpl;

public class UserDashboard {

    public UserDashboard() {

        Scanner in = new Scanner(System.in);

        BookService bookService = new BookServiceImpl();
        IssueBookService issueService = new IssueBookServiceImpl();
        ReserveBookService reserveService = new ReserveBookServiceImpl();
        BookHistoryService historyService = new BookHistoryServiceImpl();

        int choice;

        do {

            System.out.println("\n========= USER DASHBOARD =========");
            System.out.println("1. View Available Books");
            System.out.println("2. Search Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Reserve Book");
            System.out.println("6. View Book History");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");
            choice = in.nextInt();
            in.nextLine();

            switch (choice) {

            // ================= VIEW BOOK =================

            case 1: {

                BookModel books[] = bookService.getAllBooks();

                System.out.println("--------------------------------------------");
                System.out.println("Book Name\tAuthor\tPrice");
                System.out.println("--------------------------------------------");

                boolean found = false;

                for (BookModel b : books) {

                    if (b != null) {

                        found = true;

                        System.out.println(b.getName() + "\t\t"
                                + b.getAuthor() + "\t\t"
                                + b.getPrice());
                    }
                }

                if (!found) {
                    System.out.println("No Books Available");
                }

                break;
            }

            // ================= SEARCH BOOK =================

            case 2: {

                System.out.println("Enter Book Name");
                String searchBook = in.nextLine();

                BookModel book = bookService.searchBook(searchBook);

                if (book != null) {

                    System.out.println("----------------------------");
                    System.out.println("Book Name : " + book.getName());
                    System.out.println("Author    : " + book.getAuthor());
                    System.out.println("Price     : " + book.getPrice());
                    System.out.println("----------------------------");

                } else {

                    System.out.println("Book Not Found");
                }

                break;
            }

            // ================= BORROW BOOK =================

            case 3: {

                System.out.println("Enter Book Name");
                String bookName = in.nextLine();

                System.out.println("Enter Your Email");
                String email = in.nextLine();

                BookModel book = bookService.searchBook(bookName);

                if (book == null) {

                    System.out.println("Book Not Available");
                    break;
                }

                IssueBookModel issue = new IssueBookModel(bookName, email);

                if (issueService.issueBook(issue)) {

                    BookHistoryModel history =
                            new BookHistoryModel(bookName, email, "Borrowed");

                    historyService.addHistory(history);

                    System.out.println("Book Borrowed Successfully");

                } else {

                    System.out.println("Unable To Borrow Book");
                }

                break;
            }

            // ================= RETURN BOOK =================

            case 4: {

                System.out.println("Enter Book Name");
                String returnBook = in.nextLine();

                System.out.println("Enter Your Email");
                String email = in.nextLine();

                if (issueService.returnBook(returnBook)) {

                    BookHistoryModel history =
                            new BookHistoryModel(returnBook, email, "Returned");

                    historyService.addHistory(history);

                    System.out.println("Book Returned Successfully");

                } else {

                    System.out.println("Book Not Borrowed");
                }

                break;
            }

            // ================= RESERVE BOOK =================

            case 5: {

                System.out.println("Enter Book Name");
                String reserveBook = in.nextLine();

                System.out.println("Enter Your Email");
                String reserveEmail = in.nextLine();

                ReserveBookModel reserve =
                        new ReserveBookModel(reserveBook, reserveEmail);

                if (reserveService.reserveBook(reserve)) {

                    BookHistoryModel history =
                            new BookHistoryModel(reserveBook,
                                    reserveEmail,
                                    "Reserved");

                    historyService.addHistory(history);

                    System.out.println("Book Reserved Successfully");

                } else {

                    System.out.println("Reservation Failed");
                }

                break;
            }

            // ================= BOOK HISTORY =================

            case 6: {

                BookHistoryModel history[] = historyService.getHistory();

                System.out.println("-----------------------------------------------------");
                System.out.println("Book Name\tMember Email\t\tStatus");
                System.out.println("-----------------------------------------------------");

                boolean foundHistory = false;

                for (BookHistoryModel h : history) {

                    if (h != null) {

                        foundHistory = true;

                        System.out.println(h.getBookName() + "\t\t"
                                + h.getMemberEmail() + "\t"
                                + h.getStatus());
                    }
                }

                if (!foundHistory) {

                    System.out.println("No History Available");
                }

                break;
            }

            // ================= EXIT =================

            case 7:

                System.out.println("Thank You...");
                break;

            default:

                System.out.println("Invalid Choice");
            }

        } while (choice != 7);

        
    }
}