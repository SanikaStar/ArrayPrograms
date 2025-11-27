package arrays;

public class ThirdMaxElement {
	public static void main(String[] args) {
		 int [] a= {2,4,55,7,8,89};
		 System.out.println(thirdMaxEle(a));
	}
	public static int thirdMaxEle(int [] a)
	{
		int max=Integer.MIN_VALUE;
		int secMax=Integer.MIN_VALUE;
		int thirdMax=Integer.MIN_VALUE;
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				thirdMax=secMax;
				secMax=max;
				max=a[i];
			}
			else if(a[i]>secMax && a[i]!=max)
			{
				thirdMax=secMax;
				secMax=a[i];
			}
			else if(a[i]>thirdMax && a[i]!=secMax)
			{
				thirdMax=a[i];
			}
			
		}
		return thirdMax;
	}

 
}
