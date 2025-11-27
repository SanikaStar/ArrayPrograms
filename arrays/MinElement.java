package arrays;

public class MinElement {
	public static void main(String[] args) {
		int[] a= {20,30,40,50,60};
		System.out.println(MinEle(a));
	}
    public static int MinEle(int[] a)
    {
    	int min=Integer.MAX_VALUE;
    	for(int i=0;i<a.length;i++)
    	{
    		if(a[i]<min)
    		{
    			min=a[i];
    		}
    		
    	}
    	return min;
    }
}
