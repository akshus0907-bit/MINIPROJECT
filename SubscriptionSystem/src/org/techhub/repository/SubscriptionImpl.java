package org.techhub.repository;

import org.techhub.model.User;

public class SubscriptionImpl implements Subscription {

    @Override
    public void upgrade(User u) {

        if (u.getAmountPaid() >= 1000) {
            u.setPlan("Premium");
            System.out.println("Upgraded to Premium Plan");
        } else {
            System.out.println("Current Plan : " + u.getPlan());
            System.out.println("Upgrade Not Possible");
        }
    }
}