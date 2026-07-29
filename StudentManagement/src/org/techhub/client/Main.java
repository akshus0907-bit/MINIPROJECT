package org.techhub.client;

import java.util.Scanner;

import org.techhub.model.Student;
import org.techhub.repository.Evaluation;
import org.techhub.repository.EvaluationImpl;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No : ");
        int rollNo = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        int[] marks = new int[3];

        System.out.println("Enter 3 Marks :");

        for (int i = 0; i < marks.length; i++) {
            marks[i] = sc.nextInt();
        }

        Student student = new Student(rollNo, name, marks);

        Evaluation evaluation = new EvaluationImpl();

        evaluation.evaluate(student);

        sc.close();
    }

	}


