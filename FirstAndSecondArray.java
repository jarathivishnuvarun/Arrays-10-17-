package com.codegnan.Arrays;

import java.util.Scanner;

public class FirstAndSecondArray {

	public static void main(String[] args) {	
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter the Array size:");
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		int first = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
			for(int num:arr) {
				if(num >first) {
				second = first;
				first = num;
			}else if(num>second && num!=first) {
				second = num;
			}
		}
		if(second == Integer.MIN_VALUE) {
			System.out.println("no second largest element");
		}
		else {
			System.out.println("second largest element:"+second);
		}
	}

}
