package com;

import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int num1=200;
	int num2=100;
	System.out.println("Enter the operator");
	char val=sc.next().charAt(0);
	switch(val) {
	case '+':
		System.out.println(num1 + num2);
		break;
	case '-':
		System.out.println(num1 - num2);
		break;
	case '*':
		System.out.println(num1 * num2);
		break;
	case '/':
		System.out.println(num1 / num2);
		break;
	case '%':
		System.out.println(num1 % num2);
		break;
	default :
		System.out.println("Invalid option try again");
	}
	
	}
	
}

// Explain all the conditonal statements with each two examples 
// Explain concept of operators in java (all 7)
// concept of local and global variable 
	
