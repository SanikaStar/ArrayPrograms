package arrays;

import java.util.Arrays;

public class EvenOddElement {
	public static void main(String[] args) {
		int [] a= {3,4,5,6,7,8,20,1};
		System.out.println(Arrays.toString(evenOdd(a)));
		
	}
	public static int[] evenOdd(int[] a)
	{
		int[] ans=new int[a.length];
		int ansIndex=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2==0)
			{
				ans[ansIndex]=a[i];
				ansIndex++;
			}
		}
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2!=0)
			{
				ans[ansIndex]=a[i];
				ansIndex++;
			}
		}
		return ans;
	}

}
