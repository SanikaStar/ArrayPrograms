package arrays;



public class MaxElement {
	public static void main(String[] args) {
		int[] a= {10,30,50,70,30};

		System.out.println(MaxEle(a));
		
		
	}
	public static int MaxEle(int[] a)
	{
		int max=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		return max;
	}
	


}
