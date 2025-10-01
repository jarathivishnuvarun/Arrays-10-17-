package com.codegnan.Arrays;

import java.util.Scanner;

public class HeigestElementInArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the n value: ");
		int n = sc.nextInt();
		
		int[] marks = new int[n];
		int MaxElement = marks[0];
		for(int i =0;i<n;i++) {
			marks[i] = sc.nextInt();
			if(marks[i]>MaxElement) {
				MaxElement = marks[i];
			}
		} 
		System.out.println("The max element is:"+MaxElement);
	}

}
