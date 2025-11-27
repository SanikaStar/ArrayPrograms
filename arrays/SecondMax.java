package arrays;

public class SecondMax {
	public static void main(String[] args) {
		int [] a= {3,4,5,8,2,8,6};
		System.out.println("Second Max Element:"+secMax(a));
		
		
	}
	public static int secMax(int [] a)
	{
		int max=Integer.MIN_VALUE;
		int secMax=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				secMax=max;
				max=a[i];
				
			}
			else if(a[i]>secMax && a[i]!=max)
			{
				secMax=a[i];
			}
			
		}
		
		return secMax;
	}

}
