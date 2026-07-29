package org.techhub.model;
import org.techhub.model.ReserveBookModel;
public class ReserveBookModel {

    private String bookName;
    private String memberEmail;

    public ReserveBookModel() {
    }

    public ReserveBookModel(String bookName, String memberEmail) {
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