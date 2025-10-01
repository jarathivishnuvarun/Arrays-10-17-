package com.codegnan.Arrays;

import java.util.Scanner;

public class PrefixSum {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter the size array:");
		int N = sc.nextInt();
		System.out.println("Enter the No.of Querires:");
		int Q = sc.nextInt();
		
		int[] lantern = new int[N+1];//1-based indexing
		int[] prefix = new int[N+1];//1-based indexing
		//Brighten of lantern
		System.out.println("Enter the Array elements:");
		for(int i =1;i<=N;i++) {
			lantern[i] = sc.nextInt();
			prefix[i] =prefix[i-1] + lantern[i];//cumilative sum of lentern brightness
		}
		System.out.println("lantern Array:");
		for(int j : lantern) {
			System.out.print(j+" ");
		}
		System.out.println();
		System.out.println("Prefix Arrays:");
		for(int i:prefix) {
			System.out.print(i+" ");
		}
		System.out.println();
		// No of Queries for sum of brightness
		System.out.println("Enter the Start and Ending index:");
		for(int i=0;i<Q;i++) {
			int L = sc.nextInt();//start from L index
			int R = sc.nextInt();//ending index
			
			int Sum = prefix[R]-prefix[L-1];//it gives only from L to R sum
			System.out.println("The Sum of Each Query: "+Sum);
		}
		sc.close();
	}

}
