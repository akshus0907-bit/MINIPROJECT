package org.techhub.repository;

import org.techhub.model.IssueBookModel;

public interface IssueBookRepository {

	boolean issueBook(IssueBookModel model);

	IssueBookModel[] getIssuedBooks();

	boolean returnBook(String bookName);

}