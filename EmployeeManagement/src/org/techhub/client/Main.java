package org.techhub.client;

import java.util.Scanner;

import org.techhub.model.Employee;
import org.techhub.repository.CalculateTotal;
import org.techhub.repository.CalculateTotalImpl;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees : ");
        int n = sc.nextInt();

        Employee emp[] = new Employee[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEmployee " + (i + 1));

            System.out.print("Enter Id : ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Salary : ");
            double salary = sc.nextDouble();

            emp[i] = new Employee(id, name, salary);
        }

        CalculateTotal calculate = new CalculateTotalImpl();

        calculate.calculateTotal(emp);

        sc.close();
    }
}