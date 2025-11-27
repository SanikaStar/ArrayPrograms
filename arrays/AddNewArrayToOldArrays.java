package arrays;

import java.util.Arrays;

public class AddNewArrayToOldArrays {
	public static void main(String[] args) {
         int[] a= {10,20,30,40,50,60,70};
		
		int [] b= {1,2,3,4};
		System.out.println(Arrays.toString(NewArray(a,b,7)));
		
		
	}
	public static int[] NewArray(int [] a,int []b,int index)
			{
		       
		       int j=0;
		       if(index>=0 && index<=a.length)
		       {
		    	   int[] ans=new int[a.length+b.length];
		    	   for(int i=0;i<ans.length;i++)
		    	   {
		    		   if(i<index)
		    		   {
		    			   ans[i]=a[i];
		    		   }else if(i<b.length+index)
		    			   
		    		   {
		    			   ans[i]=b[j++];
		    		   }
		    		   else {
		    			   ans[i]=a[i-b.length];
		    			   
		    		   }
		    	   }
		    	   return ans;
		       }
		       return null;
			}

}
