package com.lara.sorting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
 Bubble Sort:  Bubble Sort is the simplest sorting algorithm that works by repeatedly swapping the adjacent elements if they are in wrong order.
 */
// Within the import java.util.Arrays;  package Arrays class is present 
// Arrays.toString() method is derived from import java.util.Arrays package and this method is used if you want to display array elements in a single line.
public class BubbleSort {
	private static int[] doBubbleSorting(int array1[])
	{
		
		// Outer Loop 
		for (int i = 0; i < array1.length; i++) {
			// Innner loop
			// Inner loop all iteration will be on every iteration of outer for loop
			for (int j = 0; j < array1.length-1; j++) {
				if(array1[j]<array1[j+1])
				{
					//Swapping
					int temp=array1[j];
					array1[j]=array1[j+1];
					array1[j+1]=temp;
				}	
				
			} // Inner loop closing
		}
		System.out.print(Arrays.toString(array1));
	//	System.out.println(Arrays.toString(array1));
		return array1;
	}
	// Main Method
	public static void main(String[] args) {
		int array1[]=new int[] {10,40,4,50,125,5,800,6,60,9,100,12};
		BubbleSort.doBubbleSorting(array1);
	}
}