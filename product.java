package com;
import java.util.*;
public class product {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int p = 1;
		while(n>0) {
			int d = n % 10 ;
			p *= d;
			n/= 10;
				
		}
		System.out.println(p);
	}

}
