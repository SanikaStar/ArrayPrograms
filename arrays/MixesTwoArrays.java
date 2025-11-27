package arrays;

import java.util.Arrays;

public class MixesTwoArrays {
	public static void main(String[] args) {
		int[] a= {10,20,30,40,50,60,70};
		
		int [] b= {1,2,3,4};
		System.out.println(Arrays.toString(mixedArrays(a,b,2)));
	}
	public static int[] mixedArrays(int[] a, int []b,int index)
	{
		int [] ans=new int[a.length+b.length];
		int i=0;
		
		for( i=0;i<a.length;i++)
		{
			if(i<index)
			{
				ans[i]=a[i];
			}
			
		}
		for(int j=0;j<b.length;j++)
		{
			if(i>=index)
			{
				ans[j+index]=b[j];
			}
		}
		
		 for (int j = index; j < a.length; j++) {
		        ans[j + b.length] = a[j];
		    }
		
		return ans;
		
//		//OR LOGIC
		
//		for(k=0;k<ans.length;k++)
//		{
//			if(k<index)
//			{
//				ans[k]=a[i];
//				i++;
//			}
//			else if(j<b.length)
//			{
//				ans[k]=b[j];
//				j++;
//			}
//			else {
//				ans[k]=a[i];
//				i++;
//			}
//		}
//		return ans;
	}

}
