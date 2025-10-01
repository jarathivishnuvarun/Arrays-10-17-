package com.codegnan.Arrays;

import java.lang.reflect.Array;

public class ArrayExample1 {
	public static void main(String[] args) {
		//intialize the array with repetative elements.
		int[] arr = {1,2,3,4,5,1,2,3,2,1};
		
		boolean[] processed = new boolean[arr.length];
		for(int i=0;i<arr.length;i++) {
			if(processed[i]) {
				continue;
			}
			int count =1;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]==arr[i]) {
					count++;
					processed[j]=true;
				}
			}
			System.out.println(arr[i]+" Occurs"+count+" times");
		}
	}
}