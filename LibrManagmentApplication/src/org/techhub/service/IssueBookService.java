package org.techhub.service;

import org.techhub.model.IssueBookModel;

public interface IssueBookService {

	boolean issueBook(IssueBookModel model);

	IssueBookModel[] getIssuedBooks();

	boolean returnBook(String bookName);

}