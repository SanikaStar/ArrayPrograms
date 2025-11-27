package arrays;

import java.util.Arrays;

public class RemoveDuplicates {
	public static void main(String[] args) {
		int[] a={1,2,3,2,1,5,6,3};
		frequency(a);
		System.out.println(Arrays.toString(removeDuplicates(a)));
		}
	public static int[] removeDuplicates(int [] a)
	{
		int [] freq=frequency(a);
		int negCount=0;
		for(int i=0;i<freq.length;i++)
		{
			if(freq[i]==-1)
			{
				negCount++;
			}
		}
		int [] ans=new int[a.length-negCount];
		for(int i=0,j=0;i<a.length;i++)
		{
			if(freq[i]!=-1)
			{
				ans[j]=a[i];
				j++;
			}
		}
		return ans;
	}
		
	public static int[] frequency(int[] a)
	{
		int [] count=new int[a.length];
		for(int i=0;i<a.length;i++)
       {
	       int ct=0;
	       if(count[i]!=-1)
	       {
	    	   for(int j=i+1;j<count.length;j++)
	    	   {
	    		   if(a[i]==a[j])
	    		   {
	    			   ct++;
	    			   count[j]=-1;
	    		   }
	    	   }
	    	   count[i]=ct;
	       }
          }
		return count;
	}
}
