package arrays;

import java.util.Arrays;

public class ReturnRange {
	public static void main(String[] args) {
		int [] a= {10,20,30,40,50,60,70};
		System.out.println(Arrays.toString(returnRange(a,2,5)));

	}
	public static int[] returnRange(int [] a,int first,int last)
	{
	
	     if(first>=0 && last<=a.length && first<last)
	     {	int diff=last-first;
	    	 int [] ans=new int[diff];
	       	   for(int i=first,j=0;i<last;i++)
	    	   {
	    		   if(i>=first)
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
