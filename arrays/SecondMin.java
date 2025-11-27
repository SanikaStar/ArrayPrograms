package arrays;

public class SecondMin {
	public static void main(String[] args) {
		int [] a= {4,6,7,8,9,3,2};
		System.out.println(secMin(a));
		
	}
	public static int secMin(int [] a)
	{
		int min=Integer.MAX_VALUE;
		int secMin=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<min)
			{
				secMin=min;
				min=a[i];
			}
			else if (a[i]<secMin && a[i]!=min)
			{
				secMin=a[i];
			}
		}
		return secMin;
	}

}
