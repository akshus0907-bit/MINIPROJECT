package org.techhub.Dashboard;

import java.util.Scanner;
import org.techhub.service.MemberService;
import org.techhub.service.MemberServiceImpl;
import org.techhub.model.MemberModel;
import org.techhub.service.*;
import org.techhub.model.BookModel;
import org.techhub.service.BookServiceImpl;
import org.techhub.model.IssueBookModel;
import org.techhub.service.IssueBookService;
import org.techhub.service.IssueBookServiceImpl;

public class AdminDashboard {

    public AdminDashboard() {

        Scanner in = new Scanner(System.in);
        int choice;
       BookService bookservice = new BookServiceImpl();
       MemberService memberService = new MemberServiceImpl();
       IssueBookService issueService = new IssueBookServiceImpl();

        do {

            System.out.println("========= ADMIN DASHBOARD =========");
            System.out.println("1. Add New Book");
            System.out.println("2. View Book");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Search Book");
            System.out.println("6. Add New Member");
            System.out.println("7. View All Members");
            System.out.println("8. Issue Book");
            System.out.println("9. Collect Book From Member");
            System.out.println("10. Exit");

            System.out.print("Enter Choice: ");
            choice = in.nextInt();

            switch (choice) {

            case 1:
            	in.nextLine();;
                System.out.println("enter book name , author and price of book");
                String name=in.nextLine();
                String author=in.nextLine();
                int price=in.nextInt();
                BookModel model =new BookModel(name,author,price);
                boolean result = bookservice.isAddNewBook(model);
                if(result) {
                	System.out.println("new book is added");
                }
                else{
                	System.out.println("book is not added beacuse of insufficient space");
                }
                break;

            case 2:{

                BookModel books[] = bookservice.getAllBooks();

                System.out.println("--------------------------------------------");
                System.out.println("Book Name\tAuthor\tPrice");
                System.out.println("--------------------------------------------");

                boolean found = false;

                for (BookModel b : books) {

                    if (b != null) {

                        found = true;

                        System.out.println(b.getName() + "\t\t" +
                                           b.getAuthor() + "\t\t" +
                                           b.getPrice());
                    }
                }

                if (!found) {
                    System.out.println("No Books Available");
                }

                break;
            }
            case 3:

                in.nextLine();

                System.out.println("Enter Old Book Name");
                String oldName = in.nextLine();

                System.out.println("Enter New Book Name");
                String newName = in.nextLine();

                System.out.println("Enter New Author Name");
                String newAuthor = in.nextLine();

                System.out.println("Enter New Price");
                int newPrice = in.nextInt();

                BookModel updateBook = new BookModel(newName, newAuthor, newPrice);

                if (bookservice.updateBook(oldName, updateBook)) {

                    System.out.println("Book Updated Successfully");

                } else {

                    System.out.println("Book Not Found");

                }

                break;

            case 4:

                in.nextLine();

                System.out.println("Enter Book Name");

                String deleteBook = in.nextLine();

                if (bookservice.deleteBook(deleteBook)) {

                    System.out.println("Book Deleted Successfully");

                } else {

                    System.out.println("Book Not Found");

                }

                break;

            case 5:{

                in.nextLine();

                System.out.println("Enter Book Name");

                String searchBook = in.nextLine();

                BookModel book = bookservice.searchBook(searchBook);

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
            case 6: {

                in.nextLine();

                System.out.println("Enter Member Email");
                String email = in.nextLine();

                System.out.println("Enter Member Contact");
                String contact = in.nextLine();

                MemberModel member = new MemberModel(email, contact);

                if (memberService.isAddNewMember(member)) {
                    System.out.println("Member Added Successfully");
                } else {
                    System.out.println("Member Not Added");
                }

                break;
            }

            case 7:{

                MemberModel members[] = memberService.getAllMembers();

                System.out.println("-----------------------------------------");
                System.out.println("EMAIL\t\t\tCONTACT");
                System.out.println("-----------------------------------------");

                boolean found = false;

                for (MemberModel m : members) {

                    if (m != null) {

                        found = true;

                        System.out.println(m.getEmail() + "\t" + m.getContact());
                    }
                }

                if (!found) {
                    System.out.println("No Members Available");
                }

                break;
            }
            case 8: {

                in.nextLine();

                System.out.println("Enter Book Name");
                String bookName = in.nextLine().trim();

                System.out.println("Enter Member Email");
                String memberEmail = in.nextLine().trim();

                BookModel issueBook = bookservice.searchBook(bookName);

                if (issueBook == null) {
                    System.out.println("Book Not Found");
                    break;
                }

                MemberModel issueMember = memberService.searchMember(memberEmail);

                if (issueMember == null) {
                    System.out.println("Member Not Found");
                    break;
                }

                IssueBookModel issue = new IssueBookModel(bookName, memberEmail);

                if (issueService.issueBook(issue)) {
                    System.out.println("Book Issued Successfully");
                } else {
                    System.out.println("Book Issue Failed");
                }

                break;
            }
            case 9: {

                in.nextLine();

                System.out.println("Enter Book Name");
                String returnBook = in.nextLine().trim();

                if (issueService.returnBook(returnBook)) {
                    System.out.println("Book Collected Successfully");
                } else {
                    System.out.println("Book Not Issued");
                }

                break;
            }
            case 10:
                System.out.println("Thank You...");
                break;

            default:
                System.out.println("Invalid Choice");
            }

        } while (choice != 10);

       
        }
}
    

