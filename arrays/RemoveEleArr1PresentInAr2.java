package arrays;

import java.util.Arrays;

public class RemoveEleArr1PresentInAr2 {
	public static void main(String[] args) {
		int [] a= {1,2,4,5,6};
		int [] b= {2,4,7,8};
	    System.out.println(Arrays.toString(removeEle(a,b)));
		
	}
	public static int[] removeEle(int [] a,int[] b)
	{
		boolean [] occu=new boolean[a.length];
		int ct=0;
		for(int i=0;i<b.length;i++)
		{
			for(int j=0;j<a.length;j++)
			{
				if(b[i]==a[j])
				{
					occu[j]=true;
					ct++;
				}
			}
		}
		if(ct>0)
		{
			int [] ans=new int[a.length-ct];
			for(int i=0,j=0;i<a.length;i++)
			{
				if(occu[i]!=true)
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
