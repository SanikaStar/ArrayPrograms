package arrays;

import java.util.Arrays;

public class RemoveEleFromFirstToEndIndex {
	public static void main(String[] args) {
		int[] a= {10,20,30,40,50,60,70};
		System.out.println(Arrays.toString(RemoveElements(a,3,5)));
		System.out.println(Arrays.toString(RemoveElements(a,3,5,true)));
	}
	public static int[] RemoveElements(int [] a, int firstIndex, int lastIndex)
	{
		if(firstIndex>=0 && lastIndex<=a.length && firstIndex<lastIndex)
		{
			int[] ans=new int[a.length-(lastIndex-firstIndex)];
			for(int i=0;i<a.length;)
			{
				if(i<firstIndex)
				{
					ans[i]=a[i];
					i++;
				}
				else if(i==firstIndex)
				{
					i=i+(lastIndex-firstIndex);
					
				}else if(i>=lastIndex)
				{
					ans[i-(lastIndex-firstIndex)]=a[i];
					i++;
					
				}
			}
			return ans;
		}
		return null;
	}
	
	public static int[] RemoveElements(int [] a, int firstIndex, int lastIndex,boolean inc)
	{
		if(inc)
		{
			return RemoveElements(a,firstIndex,lastIndex+1);
		}
		return RemoveElements(a,firstIndex,lastIndex);
	}

}
