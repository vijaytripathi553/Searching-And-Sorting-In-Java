package com.lara.sorting;
/*
 * Insertion Sort:
 * 
 * If current iterating value is lesser then previous iterating value then do swap.
 * In Insertion sort, i will start from 1 and j will be i.
 *  */

    import java.util.ArrayList;
	import java.util.Arrays;
	import java.util.Collections;
	import java.util.List;
	
	public class InsertionSort {
		private static int[] doInsertionSorting(int array1[])
		{
			for (int i = 0; i < array1.length; i++) {
				for (int j = i; j > 0; j--) {
					if(array1[j]<array1[j-1])
					{
						//Swapping
						int temp=array1[j];
						array1[j]=array1[j-1];
						array1[j-1]=temp;
					}
				}
			}
			System.out.println(Arrays.toString(array1));
			return array1;
		}
		// Main Method
		public static void main(String[] args) {
			int array1[]=new int[] {10,40,4,50,125,5,800,6,60,9,100,12};
			InsertionSort.doInsertionSorting(array1);
			
		}

	}
