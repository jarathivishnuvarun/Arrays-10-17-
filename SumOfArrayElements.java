package com.codegnan.Arrays;

import java.util.Scanner;

public class SumOfArrayElements{

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		if(n<2) {
			System.out.println("Enter the atleast two numbers in array");
			return;
		}
		int[] numbers=new int[n];
		System.out.print("enter "+ n +"numbers:");
		for(int i=0;i<n;i++) {
			numbers[i]=sc.nextInt();
		}
		System.out.println("Array numbers:");
		for(int i : numbers) {
			System.out.print(+i+" ");
		}
		System.out.println();
		int sum=numbers[0]+numbers[1];
		System.out.println("sum of first two numbers in array is:"+sum);
	}

}