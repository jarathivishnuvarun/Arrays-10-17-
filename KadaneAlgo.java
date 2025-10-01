package com.codegnan.Arrays;

import java.util.Scanner;

public class KadaneAlgo {
	public static int KadaneAlgo(int[] arr,int L,int R) {
		int currentMax = 0;
		int maxSoFar = Integer.MIN_VALUE;
		System.out.println("ENter the indexing numbers: ");
		for(int i=L;i<=R;i++) {
			currentMax = Math.max(arr[i],currentMax+arr[i]);
			maxSoFar = Math.max(maxSoFar, currentMax);
		}
		return maxSoFar;
	}

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter Size of array: ");
		int N = sc.nextInt();
		System.out.println("Enter Query: ");
		int Q = sc.nextInt();
		
		int[] arr = new int[N];
		for(int i =0;i<N;i++) {
			arr[i] = sc.nextInt();
		}
		for(int q =0;q<Q;q++) {
			int L = sc.nextInt()-1;
			int R = sc.nextInt()-1;
		
		System.out.println(KadaneAlgo(arr,L,R));
		}
	}

}
