package com;

import java.util.Scanner;

public class student_marks {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter students marks");
		int marks = sc.nextInt();
		if (marks > 100) {
			System.out.println("out of range");

		} else if (marks >= 90 && marks <= 100) {
			System.out.println("Distinction");
		} else if (marks >= 80 && marks <= 90) {
			System.out.println("First class");
		} else if (marks >= 70 && marks <= 80) {
			System.out.println("Second class");
		} else if (marks >= 45 && marks <= 70) {
			System.out.println("pass");
		} else {
			System.out.println("fail");
		}
	}

}
