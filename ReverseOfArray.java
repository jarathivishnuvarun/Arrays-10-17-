package com.codegnan.Arrays;

import java.util.Scanner;

public class ReverseOfArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array");
		int n = sc.nextInt();
		int[] marks = new int[n];
		for(int i =0;i<n;i++) {
			marks[i] = sc.nextInt();
		}
		int i=0;int j=marks.length-1;
		while(i<j) {
			int temp = marks[i];
			marks[i] = marks[j];
			marks[j] = temp;
			i++;
			j--;
		}
		System.out.println("Reverse Array elements: ");
		for(int num : marks) {
			System.out.print(num+" ");
		}
		sc.close();
	}

}
