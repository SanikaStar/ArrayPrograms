package arrays;

import java.util.Arrays;

public class MakePositive {
	public static void main(String[] args) {
		int[] a= {1,-2,3,-4,5,6,-7,8};
		makeEven(a);
		System.out.println(Arrays.toString(a));
		
		}
	public static void  makeEven(int[] a)
	{
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<0)
			{
				a[i]*=-1;
			
			}
		}

	}

}
