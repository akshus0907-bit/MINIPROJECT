package org.techhub.client;

import org.techhub.model.*;

public class PayrollManagement {

    public static void main(String[] args) {

        Employee emp;

        emp = new Developer(101, "Rahul", 50000, 10000);
        System.out.println("Developer Salary="+emp.CalculateSalary());
        ((Developer) emp).submitReport();
        emp.CompanyPolicy();

        System.out.println();

        emp = new Tester(102, "Sneha", 40000, 5000);
        System.out.println("Tester Salary="+emp.CalculateSalary());
        ((Tester) emp).submitReport();
        emp.CompanyPolicy();

        System.out.println();

        emp = new Manager(103, "Amit", 70000, 15000);
        System.out.println("Manager Salary="+emp.CalculateSalary());
        ((Manager) emp).submitReport();
        emp.CompanyPolicy();

    }

}