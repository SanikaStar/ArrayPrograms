package arrays;

import java.util.Arrays;

public class RemoveEleFromFirstToEndIndex2 {
	public static void main(String[] args) {
		int[] a= {10,20,30,40,50,60,70};
		System.out.println(Arrays.toString(RemoveElements(a,2,5)));
	}
	
	public static int[] RemoveElements(int [] a, int first, int last)
	{
		int diff=last-first;
		if(first>=0 && last<=a.length && first<last)
		{
			int[] ans=new int[a.length-(last-first)];
			for(int i=0;i<a.length;i++)
			{
				if(i<first)
				{
					ans[i]=a[i];
				}
				else if(i>last)
				{
					ans[i]=a[i+diff];
				}
		}
			return ans;
			
		}
		return null;
		
	}

}
