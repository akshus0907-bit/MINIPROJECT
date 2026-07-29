package org.techhub.repository;

import org.techhub.model.Employee;

public class CalculateTotalImpl implements CalculateTotal {

    @Override
    public void calculateTotal(Employee emp[]) {

        double total = 0;

        for (int i = 0; i < emp.length; i++) {
            total = total + emp[i].getSalary();
        }

        double average = total / emp.length;

        System.out.println("Total Salary : " + total);
        System.out.println("Average Salary : " + average);
    }
}