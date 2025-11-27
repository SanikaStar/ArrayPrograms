package arrays;

import java.util.Arrays;

public class RotateRight {
	public static void main(String[] args) {
		int [] a= {10,20,30,40,50,60};
		rotateRight(a);
		System.out.println(Arrays.toString(a));
		
	}
	public static void rotateRight(int [] a)
	{
		int temp;
		int j=a.length-1;
		temp=a[j];
		
		for(int i=a.length-1;i>0;i--)
		{
		   a[i]=a[i-1];
		}
		
		a[0]=temp;
		
	}
		
	
}



