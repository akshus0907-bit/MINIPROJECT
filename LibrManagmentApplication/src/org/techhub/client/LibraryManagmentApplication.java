package org.techhub.client;

import java.util.*;
import org.techhub.model.AdminModel;
import org.techhub.model.MemberModel;
import org.techhub.model.UserModel;
import org.techhub.service.ValidateUserService;

public class LibraryManagmentApplication {

	public static void main(String[] args) {
      ValidateUserService  userservice = new ValidateUserService();
		UserModel user =null;
		UserModel member[];
		
		do {
			Scanner in=new Scanner(System.in);
			System.out.println("1.Admin Login");
			System.out.println("2.User Login");
			System.out.println("3.Exit");
			System.out.println("enter your choice");
			int choice=in.nextInt();
			in.nextLine();
			System.out.println("enter username and password");
			String email=in.nextLine();
			String contact=in.nextLine();
			
			switch(choice) {
			case 1:
				user=new AdminModel(email,contact);
				userservice.ValidateUser(user);
				break;
				
			case 2:
				user =new MemberModel(email,contact);
				userservice.ValidateUser(user);
				break;
				
			case 3:
				System.exit(0);
				break;
				
				default:
					System.out.println("Wrong choice");
				}
		}while(true);
		
	}

}
