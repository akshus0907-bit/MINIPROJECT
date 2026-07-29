package org.techhub.service;

import org.techhub.model.IssueBookModel;
import org.techhub.repository.IssueBookRepository;
import org.techhub.repository.IssueBookRepositoryImpl;

public class IssueBookServiceImpl implements IssueBookService {

	IssueBookRepository repo = new IssueBookRepositoryImpl();

	@Override
	public boolean issueBook(IssueBookModel model) {
		return repo.issueBook(model);
	}

	@Override
	public IssueBookModel[] getIssuedBooks() {
		return repo.getIssuedBooks();
	}

	@Override
	public boolean returnBook(String bookName) {
		return repo.returnBook(bookName);
	}
}