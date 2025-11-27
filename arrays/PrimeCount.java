package arrays;

public class PrimeCount {
	public static void main(String[] args) {
		int [] a= {10,11,12,7,9,5,3};
		System.out.println(primeCount(a));
		}
	public static int primeCount(int []a)
	{
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(isPrime(a[i]))
			{
				count++;
			}
			
		}
		return count;
	}
		
     public static boolean isPrime(int ele)
     {
    	 int den=2;
    	while (ele/2>den)
    	{
    		if(ele%den==0)
    		{
    			return false;
    		}
    	
    	else 
    		den++;
    	}
    	 return true;
     }
  }

