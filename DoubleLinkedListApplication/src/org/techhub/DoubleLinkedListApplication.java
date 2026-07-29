package org.techhub;

import java.util.Scanner;

public class DoubleLinkedListApplication {

    private Node head;

    // Insert at Beginning
    public void insertAtBeg(int data) {
        if (head == null) {
            head = new Node(data, null);
        } else {
            Node temp = new Node(data, null);
            temp.setNext(head);
            head = temp;
        }
    }

    // Insert at End
    public void insertAtEnd(int data) {
        if (head == null) {
            head = new Node(data, null);
        } else {
            Node temp = head;

            while (temp.getNext() != null) {
                temp = temp.getNext();
            }

            Node newNode = new Node(data, null);
            temp.setNext(newNode);
        }
    }

    // Display Linked List
    public void show() {
        if (head == null) {
            System.out.println("Linked List is Empty");
        } else {
            Node temp = head;

            while (temp != null) {
                System.out.print(temp.getData() + " -> ");
                temp = temp.getNext();
            }
            System.out.println("NULL");
        }
    }

    // Nested Node Class
    private class Node {

        private int data;
        private Node next;

        public Node() {
        }

        public Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }

        public void setData(int data) {
            this.data = data;
        }

        public int getData() {
            return data;
        }

        public void setNext(Node next) {
            this.next = next;
        }

        public Node getNext() {
            return next;
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        DoubleLinkedListApplication list = new DoubleLinkedListApplication();

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Insert At Beginning");
            System.out.println("2. View Linked List");
            System.out.println("3. Insert At End");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice : ");

            choice = in.nextInt();

            switch (choice) {

            case 1:
                System.out.print("Enter Data : ");
                int data = in.nextInt();
                list.insertAtBeg(data);
                System.out.println("Node Inserted Successfully.");
                break;

            case 2:
                list.show();
                break;

            case 3:
                System.out.print("Enter Data : ");
                data = in.nextInt();
                list.insertAtEnd(data);
                System.out.println("Node Inserted Successfully.");
                break;

            case 4:
                System.out.println("Thank You...");
                break;

            default:
                System.out.println("Wrong Choice");
            }

        } while (choice != 4);

        in.close();
    }
}