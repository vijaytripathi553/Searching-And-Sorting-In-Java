package com.lara.sorting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class QuickSort {
	// Main Method
	public static void main(String[] args) {
		int array1[]=new int[] {50,40,30,20,10};
		int result[]=quickSort(array1);
		System.out.println(Arrays.toString(result));
	}
	//Method to sort the array elements using quick sort
	private static int[] quickSort(int[] array1)
	{
		//Base Case
		if(array1.length<=1)
		{
			return array1;
		}
		// STEP 1: Pick the pivot and it's up to you how you pick as element can become the pivot
		int pivot=array1[array1.length/2];
		System.out.println("Pivot Chosen: "+pivot +" from "+ Arrays.toString(array1));
		List<Integer> list=new ArrayList<>();
		List<Integer> list1=new ArrayList<>();
		List<Integer> list2=new ArrayList<>();
		// STEP 2: Partioning: Element lesser then the pivot will go to left array and > then pivot will go to the right array
         for (int i = 0; i < array1.length; i++)
         {
     			if(array1[i]<pivot)
     			{
     				list.add(array1[i]);
     			}
     			else if(array1[i]>pivot)
     			{
     				list1.add(array1[i]);
     			}
     			else
     			{
     				list2.add(array1[i]);
     				
     			}
     		}
      
        int leftArray[]=new int[list.size()];
 		int rightArray[]=new int[list1.size()];
 		int pivotArray[]=new int[list2.size()];
 		for (int i = 0; i < list.size(); i++) 
 		{
 			leftArray[i]=list.get(i);
		}
 		for (int i = 0; i < list1.size(); i++)
 		{
 			rightArray[i]=list1.get(i);
 		}
 		for (int i = 0; i < list2.size(); i++)
 		{
 			pivotArray[i]=list2.get(i);
 		}
 		System.out.println("Left:"+Arrays.toString(leftArray)+" | Right:"+Arrays.toString(rightArray));
		//STEP 3: Repeat the process of comparing (recursively) with the pivot until one or none element left
 		leftArray=quickSort(leftArray);
 		rightArray=quickSort(rightArray);
		int mergedArray[]=new int[leftArray.length+pivotArray.length+rightArray.length];
		System.arraycopy(leftArray, 0, mergedArray, 0, leftArray.length);
		System.arraycopy(pivotArray, 0, mergedArray, leftArray.length, pivotArray.length);
		System.arraycopy(rightArray, 0, mergedArray, leftArray.length+pivotArray.length, rightArray.length);
		return mergedArray;
	}
}