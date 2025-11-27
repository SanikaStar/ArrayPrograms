package arrays;

import java.util.Arrays;

public class InsetEleLast {
	public static void main(String[] args) {
		int [] a = {5,3,6,7,8};
		System.out.println(Arrays.toString(insertLast(a,27)));
		
	}
	public static int[] insertLast(int [] a,int ele)
	{
		int [] ans=new int [a.length+1];
		for(int i=0; i<ans.length;i++)
		{
			if(i<a.length)
			{
				ans[i]=a[i];
				
			}else if(i==a.length)
			{
				ans[i]=ele;
			}
		}
		return ans;
	}

}
