package arrays;

import java.util.Arrays;

public class MissingElementArrays {
	public static void main(String[] args) {
		int [] a= {1,2,3,5,6,7};
		
		int diff=a[1]-a[0];
		for(int i=1;i<a.length;i++)
		{
			if(a[i]-a[i-1]!=diff)
			{
				int missing=a[i-1]+diff;
				System.out.println(missing);
				break;
			}
		}
		System.out.println(Arrays.toString(a));
	
		
	}
	

}
