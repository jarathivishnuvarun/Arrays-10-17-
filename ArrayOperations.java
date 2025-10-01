package com.codegnan.Arrays;

import java.util.Scanner;

public class ArrayOperations {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter the n value:");
		            /*
		             * int[] arr = {10,20,30,40,50};
		             * arr[2] = 40; 
		             * System.out.println(arr[2]);
			         ------------------------------
					 * int n = sc.nextInt();
					 * int sum =0;
					 * 
					 * int[] arr = new int[n]; 
					 * for(int i =0;i<n;i++) { 
					 * arr[i] = sc.nextInt();
					 * sum+=arr[i]; 
					 * } 
					 * System.out.println(sum);
					 --------------------------------
					 */
					
					int n = sc.nextInt();
					int Average;
					int sum = 0;
					
					int[] marks = new int[n];
					for(int i = 0;i<n;i++) {
						marks[i] = sc.nextInt();
						
						sum+=marks[i];
					}
					
						Average = sum/marks.length;
						System.out.println("The Average of Array elements is: "+Average);
						
						sc.close();
		}

	}