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

public class Book {
	private int bookId;
	private String bookName;
	private int price;
	
	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Book() {}
	
	public Book(int bookId ,String bookName,int price) {
		this.bookId=bookId;
		this.bookName=bookName;
		this.price=price;
	}

}
