package org.techhub.repository;

import org.techhub.model.IssueBookModel;

public class IssueBookRepositoryImpl implements IssueBookRepository {

	private static IssueBookModel issueBooks[] = new IssueBookModel[100];
	private static int index = 0;
	@Override
	public boolean issueBook(IssueBookModel model) {

		if (index < issueBooks.length) {
			issueBooks[index] = model;
			index++;
			return true;
		}

		return false;
	}

	@Override
	public IssueBookModel[] getIssuedBooks() {
		return issueBooks;
	}

	@Override
	public boolean returnBook(String bookName) {

		for (int i = 0; i < index; i++) {

			if (issueBooks[i] != null &&
					issueBooks[i].getBookName().equalsIgnoreCase(bookName)) {

				for (int j = i; j < index - 1; j++) {
					issueBooks[j] = issueBooks[j + 1];
				}

				issueBooks[index - 1] = null;
				index--;

				return true;
			}
		}

		return false;
	}
}