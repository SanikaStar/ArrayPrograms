package arrays;

import java.util.Arrays;

public class MergeWithHalfRev {
	public static void main(String[] args) {
	int [] ar1= {10,20,30,40,50,60};
	int [] ar2= {70,80,90,100};
	System.out.println(Arrays.toString(HalfRev(ar1,ar2)));
}
	public static int[] HalfRev(int[] ar1,int[] ar2) {
		int mem=0;
		int [] ans=new int[ar1.length+ar2.length];

		for(int i=0;i<ar1.length;i++,mem++) {
			ans[mem]=ar1[i];
			
		}
		for(int i=ar2.length-1;i>=0;i--,mem++)
		{
			ans[mem]=ar2[i];
		}
		return ans;
	}

}
