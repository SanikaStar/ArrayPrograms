package arrays;

import java.util.Arrays;

public class RecursiveMergeSort {
	public static void main(String[] args) {
		int []a = {-8,3,6,4,-2,1,9,5,10,0,1};
		mergeSort(a,0,a.length-1);
		System.out.println(Arrays.toString(a));
	}
	public static void mergeSort(int [] a,int start ,int end)
	{
		if(start<end)
		{
			int mid=(start+end)/2;
			mergeSort(a,start,mid);
			mergeSort(a,mid+1,end);
			mergeSameArray(a,start,mid,end);
		}
	}
//	public static int[] merge(int [] a,int[] b)
//	{
//		int [] ans=new int[a.length+b.length];
//		int i=0,j=0,k=0;
//		while(i<a.length && j<b.length)
//		{
//			if(a[i]<=b[j])
//			{
//				ans[k++]=a[i++];
//			}else if(a[i]>b[j])
//			{
//				ans[k++]=b[j++];
//			}
//		}
//		while(i<a.length)
//		{
//			ans[k++]=a[i++];
//		}
//		while(j<b.length)
//		{
//			ans[k++]=b[j++];
//		}
//		return ans;
//	}
//	
	public static void mergeSameArray(int [] a,int start,int mid,int end)
	{
		int[] ans=new int [a.length];
		int i=start,j=mid+1,k=start;
		while(i<=mid && j<=end)
		{
			if(a[i]<=a[j])
			{
				ans[k++]=a[i++];
				
			}else if(a[i]>a[j])
			{
				ans[k++]=a[j++];
			}
		}
		while(i<=mid)
		{
			ans[k++]=a[i++];
		}
		while(j<=end)
		{
			ans[k++]=a[j++];
		}
		 for(int k2=start;k2<=end;k2++)
		 {
			 a[k2]=ans[k2];
		 }
     }

}
