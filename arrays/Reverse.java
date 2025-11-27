package arrays;

import java.util.Arrays;

public class Reverse {
	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,6,7,8};
		rev(a);
          System.out.println(Arrays.toString(a));	
	}
	
	public static void rev(int [] a) {
	int i=0,j=a.length-1;
	while(i<=j)
	{
//		int temp=a[i];
//		a[i]=a[j];
//		a[j]=temp;
		
		
		a[i]=a[i]+a[j];
		a[j]=a[i]-a[j];
		a[i]=a[i]-a[j];
		
		i++;
		j--;
		
	}
	}
}
