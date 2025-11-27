package arrays;

import java.util.Arrays;

public class InsertElement {
	public static void main(String[] args) {
		int [] a = {5,3,6,7,8};
	System.out.println(Arrays.toString(insertEle(a,27,2)));
		
	}
	public static int[] insertEle(int [] a,int ele,int index)
	{
		
		int [] ans= new int[a.length+1];
		
		if(index>=0 && index<a.length) {
			
			
		for(int i=0;i<ans.length;i++)
		{
			if(i<index)
			{
				ans[i]=a[i];
			}
			else if(i==index)
			{
				ans[i]=ele;
			}
			else {
				ans[i]=a[i-1];
			}
			
		}
		
		
		
		}
		return ans;
	}

}
