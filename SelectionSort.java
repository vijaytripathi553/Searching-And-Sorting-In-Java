package com.lara.sorting;

/*
 * Selection Sort:  
 * It is opposite to Bubble sort.
 * Selection sort is a simple sorting algorithm. ...
 *  The smallest element is selected from the unsorted array and swapped with the leftmost element, and that element becomes a part of the sorted array.
 *  This process continues moving unsorted array boundary from one element to the right.
 */
    import java.util.ArrayList;
	import java.util.Arrays;
	import java.util.Collections;
	import java.util.List;
	
	public class SelectionSort {
		private static int[] doSelectionSorting(int array1[])
		{
		
			for (int i = 0; i < array1.length; i++) {
				//Step 1:Finding the index position in which we have minimum value
				int minValueIndex=i;
				for (int j =i+1 ; j < array1.length; j++) {
					if(array1[j]<=array1[minValueIndex])
					{
						minValueIndex=j;
					}
				}
				//Step 2: Then once we got the index position of min value we swap the elements
				int temp=array1[i];   //storing array1[i] value in temp
				array1[i]=array1[minValueIndex];
				array1[minValueIndex]=temp;
			}
			return array1;
		}
		// Main Method
		public static void main(String[] args) {
			int array1[]=new int[] {10,40,4,50,125,5,800,6,60,9,100,2};
			int result[]=doSelectionSorting(array1);
			System.out.println(Arrays.toString(result));
		}
	}
