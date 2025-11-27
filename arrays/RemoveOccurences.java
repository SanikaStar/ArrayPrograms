package arrays;

import java.util.Arrays;

public class RemoveOccurences {
	public static void main(String[] args) {
		int [] a= {10,20,30,20,40,50,50,60};
		System.out.println(Arrays.toString(removeOccurences(a,20)));
		
	}
	public static int[] removeOccurences(int [] a,int ele)
	{
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==ele)
			{
				count++;
			}
		}
		if(count>0)
		{
			int [] ans=new int[a.length-count];
			for(int i=0,j=0;i<a.length;i++)
			{
				if(a[i]!=ele)
				{
					ans[j]=a[i];
					j++;
				}
			}
			return ans;
		}
		return a;
	}

}
