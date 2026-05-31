package com;

import java.util.Scanner;

public class ternary {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number");
	int x =sc.nextInt();
	String y =x%2==0?"even":"odd";
	System.out.println(y);
	System.out.println(x % 2==0 ?"even":"odd");
	}

}