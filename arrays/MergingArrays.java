package arrays;

import java.util.Arrays;

public class MergingArrays {
	public static void main(String[] args) {
		int [] ar1= {10,20,30,40,50,60};
		int [] ar2= {70,80,90,100};
		System.out.println(Arrays.toString(MergeArrays(ar1,ar2)));
	}
	public static int[] MergeArrays(int [] ar1,int[] ar2) {
		int [] ans=new int[ar1.length+ar2.length];
//		int mem=0;
//		for(int i=0;i<ar1.length;i++,mem++) {
//			ans[mem]=ar1[i];
//		}
//		for(int i=0;i<ar2.length;i++,mem++) {
//			ans[mem]=ar2[i];
//		}
//		return ans;
		
		
		for(int i=0;i<ans.length;i++)
		{
			if(i<ar1.length)
			{
				ans[i]=ar1[i];
			}
			else {
				ans[i]=ar2[i-ar1.length];
			}
		}
		return ans;
	}

}
