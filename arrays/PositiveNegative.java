package arrays;

import java.util.Arrays;

public class PositiveNegative {
	public static void main(String[] args) {
		int [] ar= {3,-2,1,10,8,-3,-9,0};
	    arrangePosNeg(ar);
	    System.out.println(Arrays.toString(ar));
		
	}
	public static void arrangePosNeg(int[] ar)
	{
		int i=0,j=ar.length-1;
		while(i<j)
		{
			while(ar[i]<0)
			{
				i++;
			}
			while(ar[j]>=0) {
				j--;
			}
			if(i<j)
			{
				int temp=ar[i];
				ar[i]=ar[j];
				ar[j]=temp;
//				i++;
//				j--;
			}
		}
		
	}

}
