package org.techhub.model;

public class AdminModel  extends UserModel {
	private int Sal;
	public AdminModel(String email,String Contact) {
		super(1,"ADMIN",email,Contact);
	}
}
