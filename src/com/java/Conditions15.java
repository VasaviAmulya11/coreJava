
package com.java;

import java.util.Scanner;

public class Conditions15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the age:");
        int age = sc.nextInt();

        if (age >= 0 && age <= 5) {
            System.out.println("You are a kid");

        } else if (age <= 12) {
            System.out.println("You are a child");

        } else if (age <= 19) {
            System.out.println("You are a teenager");

        } else if (age <= 35) {
            System.out.println("You are young");

        } else if (age <= 60) {
            System.out.println("Middle age");

        } else if (age > 60) {
            System.out.println("Senior citizen");

        } else {
            System.out.println("Invalid age");
        }

    }
}
