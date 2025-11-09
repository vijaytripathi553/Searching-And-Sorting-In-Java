package com.lara.sorting;
import java.util.Arrays;
public class MergeSort {
	// Main Method
	public static void main(String[] args) {
		int array1[]=new int[] {3,0,1,5,2,4};
		int result[]=divideArrayIntoSubArrays(array1);
		System.out.println(Arrays.toString(result));
	}
	// Method which will divide the array into sub arrays recursuvely
	private static int[] divideArrayIntoSubArrays(int array1[]) 
	{
		int arraySize=array1.length;
		int mid=array1.length/2;
		
		// Initially we are dividing the array into 2 parts
		int leftArray[]=new int[mid];
		int rightArray[]=new int[arraySize-mid];
		int k=0;
		// Base Case to stop execution. >2 because if array left with only 2 elements then we can't divide that array into sub arrays
		if(arraySize<=1)
		{
			return array1;
		}
			// creating left subarray
			for (int i = 0; i < mid; i++) {
				 leftArray[i]=array1[i];
				 System.out.println("Left Array:"+leftArray[i]);
			}
			//creating right subarray
			for (int j = mid; j <array1.length ; j++) {
				rightArray[k]=array1[j];
				k++;
				 //System.out.println("Right Array:"+rightArray[k]);
			}
			//recursive call on left and right array to to divide the array into subarrays
			leftArray = divideArrayIntoSubArrays(leftArray);
			rightArray = divideArrayIntoSubArrays(rightArray);
 // sorting the left subarray
			//divideArrayIntoSubArrays(rightArray);// sorting the right subarray
			int result[]=merge(array1,leftArray,rightArray);// Merging L and R into A as sorted list.
			System.out.println(Arrays.toString(result));
		return array1;
	}
	// Method for merging the array (conquer)
	private static int[] merge(int array1[], int leftArray[],int rightArray[] )
	{
		// Using 2 pointer technique we are comparing the 2 array namely leftArray and rightArray elements and merging into an original array
		System.out.println("Inside merge method");
		int i=0,j=0,k=0;
		int leftArraySize=leftArray.length;
		int rightArraySize=rightArray.length;
		while(i<leftArraySize && j<rightArraySize)
		{
			// Here we are using 3 pointer technique for comparing 2 array elements
		if(leftArray[i]<rightArray[j])
		{
			array1[k]=leftArray[i];
			i++;
		}
		else
		{
			array1[k]=rightArray[j];
			j++;
		}
		k++;
		}
		// Below logic is to add remaining elements which left in thr array after the comparision. Lets comparion is done but since in one of the array more elements are there compare to 1st array then after the comariond whichever elements left we add those elements in the 
		while(i<leftArraySize)
		{
			array1[k]=leftArray[i];
			i++;
			k++;
		}
		while(j<rightArraySize)
		{
			array1[k]=rightArray[j];
			j++;
			k++;
		}
		System.out.println(Arrays.toString(array1));
		return array1;
	}
}