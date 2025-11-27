package arrays;

import java.util.Arrays;

public class PositiveAndNegativeOneSide {
	public static void main(String[] args) {
		int [] a= {2,-3,5,-4,6,-5,7,-8};
		
		positiveNegative(a);
		System.out.println(Arrays.toString(a));
	}
	public static void positiveNegative(int[] a)
	{
		int[] ans= new int[a.length];
		int p=0;
		int n=a.length-1;
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>=0)
			{
				ans[p++]=a[i];
				
			}
			else {
				ans[n--]=a[i];
				
			}
		}
		for(int i=0;i<a.length;i++)
		{
			a[i]=ans[i];
		}
	}

}
