package org.techhub.repository;

import org.techhub.model.Student;

public class EvaluationImpl implements Evaluation {

    @Override
    public void evaluate(Student s) {

        int total = 0;

        for (int mark : s.getMarks()) {
            total += mark;
        }

        double percentage = (double) total / s.getMarks().length;

        String grade;

        if (percentage > 75) {
            grade = "A";
        } else if (percentage >= 60) {
            grade = "B";
        } else if (percentage >= 50) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        System.out.println("------ Student Report ------");
        System.out.println("Roll No : " + s.getRollNo());
        System.out.println("Name : " + s.getName());
        System.out.printf("Percentage : %.2f\n", percentage);
        System.out.println("Grade : " + grade);

        if (percentage > 90) {
            System.out.println("Status : Topper");
        } else {
            System.out.println("Status : Normal Student");
        }
    }
}