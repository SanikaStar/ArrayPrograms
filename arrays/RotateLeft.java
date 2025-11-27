package arrays;

import java.util.Arrays;

public class RotateLeft {
	public static void main(String[] args) {
		int [] a= {10,20,30,40,50,60};
		rotateLeft(a);
		System.out.println(Arrays.toString(a));
		
	}
	public static void rotateLeft(int [] a)
	{
		
		
		int temp=a[0];
		int j=a.length-1;
		for(int i=1;i<a.length;i++) {
			a[i-1]=a[i];
			}
		a[j]=temp;
		}

}
