package org.techhub.service;

import org.techhub.Dashboard.AdminDashboard;
import org.techhub.Dashboard.UserDashboard;
import org.techhub.model.MemberModel;
import org.techhub.model.UserModel;

public class ValidateUserService {

    MemberService memberService = new MemberServiceImpl();

    public void ValidateUser(UserModel user) {

        // Admin Login
        if (user.getEmail().equalsIgnoreCase("admin@gmail.com")
                && user.getContact().equals("12345")) {

            System.out.println("Admin Login Success...");
            new AdminDashboard();
            return;
        }

        // User Login
        MemberModel member = memberService.searchMember(user.getEmail());

        if (member != null && member.getContact().equals(user.getContact())) {

            System.out.println("User Login Success...");
            new UserDashboard();

        } else {

            System.out.println("Invalid Username and Password");
        }
    }
}