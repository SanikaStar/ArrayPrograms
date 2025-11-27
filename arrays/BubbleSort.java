package arrays;

import java.util.Arrays;


public class BubbleSort {
	public static void main(String[] args) {
		
		int[] a={100,30,3,1,-8};
		bubbleSort(a);
				System.out.println(Arrays.toString(a));
				binarySearch(a,5);
//			
//		System.out.println((binarySearch(a,3)));
		
	}
	public static void bubbleSort(int []a )
	{
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a.length-1-i;j++)
			{
				
				if(a[j]>a[j+1])
				{
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
	}
	
	public static void  binarySearch(int [] a,int search)
	{
		bubbleSort(a);
		int start=0,end=a.length-1;
		int mid=(start+end)/2;
		while(start<=end)
		{
			if(a[mid]==search)
			{
//				return mid;
				System.out.println("Element is found at index:"+mid);
				break;
				}
			
			else if(search>a[mid])
			{
				start=mid+1;
			}
			else if(search<a[mid])
			{
				end=mid-1;
			}
			mid=(start+end)/2;
		}
//		return -1;
		if(start>end) {
			System.out.println(" Element is not found");
		}
	}
}
			
