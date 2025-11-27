package arrays;

import java.util.Arrays;

public class ReturnOccurences {
	public static void main(String[] args) {
		int [] a= {10,20,30,20,40,50,20,60};
		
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
		System.out.println("count is :"+count);
		if(count>0)
		{
			int [] ans=new int[count];
			for(int i=0,j=0;i<a.length;i++)
			{
				if(a[i]==ele)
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


