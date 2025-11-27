package arrays;

import java.util.Arrays;

public class UnionWithoutDuplicates {
	public static void main(String[] args) {
		int [] a= {1,2,3,4,5,2};
		int[] b= {2,4,7,7,8};
		System.out.println(Arrays.toString(union(a,b)));
	}
	public static int[] union(int [] a,int[] b)
	{
		int[] temp = new int [a.length+b.length];
		int mem=0;
		for(int i=0;i<a.length;i++)
		{
			boolean found=false;
		     for(int j=0;j<mem;j++)
		     {
		    	 if(temp[j]==a[i])
		    	 {
		    		 found=true;
		    		 break;
		    	 }
		     }
		     if(!found)
		     {
		    	 temp[mem++]=a[i];
		    }
		 }
		for(int i=0;i<b.length;i++)
		{
			boolean found=false;
		     for(int j=0;j<mem;j++)
		     {
		    	 if(temp[j]==b[i])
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
		
		int [] ans=new int[mem];
		for(int i=0;i<mem;i++)
		{
			ans[i]=temp[i];
		}
		return ans;
      }

}