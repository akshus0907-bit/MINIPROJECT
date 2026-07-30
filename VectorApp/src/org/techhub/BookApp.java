/*Q15.Create Book class:
bookId
bookName
price
Store books in Vector and calculate total price of all books.
Description
Logical operation:
total = total + price
Input
1 Java 500
2 SQL 350
3 Python 400
Output
Total Book Price = 1250*/


package org.techhub;
import java.util.*;

public class BookApp {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		Vector v=new Vector();
		System.out.println("enter number of books");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter bookId ,bookName,price");
			int bookId=in.nextInt();
			String bookName=in.nextLine();
			in.nextLine();
			int price=in.nextInt();
			
			Book b=new Book(bookId,bookName ,price);
			v.add(b);
		}
		int total=0;
		for(int i=0;i<v.size();i++) {
			Book b1=(Book)v.get(i);
			 total=total+b1.getPrice();
			}
		System.out.println("total book price="+total);
	}

}
