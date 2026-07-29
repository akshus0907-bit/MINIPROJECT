package org.techhub.model;

public class IssueBookModel {

	private String bookName;
	private String memberEmail;

	public IssueBookModel() {
	}

	public IssueBookModel(String bookName, String memberEmail) {
		this.bookName = bookName;
		this.memberEmail = memberEmail;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getMemberEmail() {
		return memberEmail;
	}

	public void setMemberEmail(String memberEmail) {
		this.memberEmail = memberEmail;
	}
}