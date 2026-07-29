package org.techhub.client;

import java.util.Scanner;

import org.techhub.model.User;
import org.techhub.repository.Subscription;
import org.techhub.repository.SubscriptionImpl;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter Name : ");
        String name = in.nextLine();

        System.out.print("Enter Plan : ");
        String plan = in.nextLine();

        System.out.print("Enter Amount Paid : ");
        int amount = in.nextInt();

        User u = new User(name, plan, amount);

        Subscription sub = new SubscriptionImpl();

        sub.upgrade(u);

        in.close();
    }
}