package arrays;

import java.util.Arrays;

public class RemoveElement {
	public static void main(String[] args) {
		int [] a= {5,3,6,7,8,2};
		System.out.println(Arrays.toString(removeEle(a,7)));
	}
	
	public static int[] removeEle(int[] a,int ele)
	{
		int []ans=new int[a.length-1];
		int i=0;
		for( i=0;i<a.length;i++)
		{
			if(a[i]==ele)
			{
				break;
			}
		}
		if(i<a.length)
		{
			for(int j=0;j<a.length;j++)
			{
				if(j<i) {
					ans[j]=a[j];
				}
				else if(j>i)
				{
					ans[j-1]=a[j];
				}
			}
			return ans;
		}
		return a;
	}

}
