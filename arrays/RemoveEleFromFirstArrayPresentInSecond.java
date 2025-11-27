package arrays;

import java.util.Arrays;

public class RemoveEleFromFirstArrayPresentInSecond {
	public static void main(String[] args) {
		int [] a= {10,20,30,40,50,60};
		int [] b= {10,100,20};
		System.out.println(Arrays.toString(removeEle(a,b)));
	}
	public static int[] removeEle(int [] a,int[] b)
	{    
		int ct=0;
		for(int j=0;j<b.length;j++)
		{
			for(int i=0;i<a.length;j++)
			{
			if(b[j]==a[i])
			{
				ct++;
			}
		}
		}
		if(ct>0)
		{
			int mem=0;
			int [] ans=new int[a.length-ct];
			for(int j=0;j<b.length;j++)
			{
				for(int i=0;i<a.length;i++)
				
				if(a[i]!=b[j])
				{
					ans[mem++]=a[i];
					
				}else {
					i++;
					j++;
				}
			}
			return ans;
				
		}
		return null;
	}

}
