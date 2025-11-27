package arrays;

public class ThirdMinElement {
	public static void main(String[] args) {
		int [] a= {4,6,7,8,9,3,2};
		System.out.println(thirdMin(a));
		
	}
	public static int thirdMin(int [] a)
	{
		int min=Integer.MAX_VALUE;
		int secMin=Integer.MAX_VALUE;
		int thirdMin=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<min)
			{
				thirdMin=secMin;
				secMin=min;
				min=a[i]; 
			}
			else if (a[i]<secMin && a[i]!=min)
			{
				thirdMin=secMin;
				secMin=a[i];
			}
			else if(a[i]<thirdMin && a[i]!=secMin)
			{
				thirdMin=a[i];
			}
		}
		return thirdMin;
	}

}
