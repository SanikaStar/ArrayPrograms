package arrays;

import java.util.Arrays;

public class Union {
	public static void main(String[] args) {
		int [] a= {1,2,3,4,5};
		int[] b= {2,4,7,8};
		System.out.println(Arrays.toString(union(a,b)));
	}
	
	public static int[] union(int [] a,int[] b)
	{
		int[] temp = new int [a.length+b.length];
		int mem=0;
		for(int i=0;i<a.length;i++)
		{
			temp[mem++]=a[i];
		}
		
		for(int i=0;i<b.length;i++)
		{
			boolean found=false;
			for(int j=0;j<a.length;j++)
			{
				if(b[i]==a[j])
				{
					found=true;
					break;
				}
			}
			if(!found)
			{
				temp[mem++]=b[i];
			}
		}
		
		int[] ans=new int[mem];
		for(int i=0;i<mem;i++)
		{
			ans[i]=temp[i];
		}
		
		return ans;
	}

}
