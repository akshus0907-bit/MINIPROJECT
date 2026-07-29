package org.techhub.model;

public class MemberModel extends UserModel{
	public MemberModel() {
		
	}
	public MemberModel(String email,String contact) {
		super(2,"MEMBER",email,contact);
		
	}
	
}
