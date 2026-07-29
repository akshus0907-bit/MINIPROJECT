package org.techhub.model;

public class BookHistoryModel {

    private String bookName;
    private String memberEmail;
    private String status;

    public BookHistoryModel() {
    }

    public BookHistoryModel(String bookName, String memberEmail, String status) {
        this.bookName = bookName;
        this.memberEmail = memberEmail;
        this.status = status;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}