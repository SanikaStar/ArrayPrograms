package arrays;

import java.util.Arrays;

public class HalfRev {
	public static void main(String[] args) {
		int [] ar= {10,20,30,40,60,50};
		System.out.println(Arrays.toString(halfrev(ar)));
		
	}
	public static int[] halfrev(int [] ar) {
		
		int ans[]=new int[ar.length];
		
//		for(int i=0;i<=ar.length/2;i++) {
//			ans[i]=ar[i];
//			
//		}
//		for(int i=ar.length-1,j=ar.length/2;i>=ar.length/2;i--,j++) 
//		{
//			ans[j]=ar[i];
//		}
//		return ans;
		
		for(int i=0,j=ar.length-1;i<ar.length;i++) {
			if(i<=ar.length/2) {
				ans[i]=ar[i];
				
			}else {
				ans[i]=ar[j];
				j--;
			}
		}
		return ans;
	}
	
	

}
