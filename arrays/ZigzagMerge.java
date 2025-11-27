package arrays;

import java.util.Arrays;

public class ZigzagMerge {
	public static void main(String[] args) {

	int [] ar1= {10,20,30,40,50,60};
	int [] ar2= {70,80,90,100};
	System.out.println(Arrays.toString(zigzag(ar1,ar2)));

}

    public static int[] zigzag(int[] ar1,int[] ar2)
    {
	
	int [] ans=new int[ar1.length+ar2.length];
	int mem=0;
	if(ar1.length>ar2.length)
	{
		int i;
		for(i=0;i<ar2.length;i++,mem+=2)
		{
			ans[mem]=ar1[i];
			ans[mem+1]=ar2[i];
		}
		while(i<ar1.length) {
			ans[mem]=ar1[i];
			mem++;
			i++;
		}
	}
		else
		{
			if(ar1.length<ar2.length)
			{
				int i;
				for(i=0;i<ar2.length;i++,mem+=2)
				{
					ans[mem]=ar1[i];
					ans[mem+1]=ar2[i];
				}
				while(i<ar1.length) {
					ans[mem]=ar1[i];
					mem++;
					i++;
				}
			}
			
		
	else {
		int i;
		for(i=0;i<ar2.length;i++,mem+=2)
		{
			ans[mem]=ar1[i];
			ans[mem+1]=ar2[i];
		}
		
	}
	}
	   return ans;
    }
 
}
    
    

