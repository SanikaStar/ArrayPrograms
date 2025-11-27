package arrays;

import java.util.Arrays;

public class PositiveAndNegativeOneSide2 {
	public static void main(String[] args) {
		int [] a= {2,-3,5,-4,6,-5,7,-8};
		pAndn(a);
		System.out.println(Arrays.toString(a));
	}
		public static void pAndn(int[] a)
		{
			int [] ans=new int[a.length];
			int j=0;
			
			for(int i=0;i<a.length;i++)
			{
				if(a[i]>=0)
				{
					ans[j++]=a[i];
					
				}
			}

			for(int i=0;i<a.length;i++)
			{
				if(a[i]<=0)
				{
					ans[j++]=a[i];
					
				}
			}	
			for(int i=0;i<a.length;i++)
			{
				a[i]=ans[i];
			}
	}

}
