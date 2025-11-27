package arrays;

public class SumOfEvenOdd {
	public static void main(String[] args) {
		
	
	int [] ar= {10,23,30,45,50};
	int evenSum=0;
	int oddSum=0;
	
	for(int i=0;i<ar.length;i++)
	{
		if(ar[i]%2==0) {
			evenSum+=ar[i];
	}else {
		oddSum+=ar[i];
	      }
	}
	System.out.println("Even Numbers Sum="+evenSum);	
	System.out.println("odd Numbers Sum="+oddSum);
	
	if(evenSum==oddSum)
	{
		System.out.println("Count is Equal");	
	}else {
		System.out.println("Count is not Equal");	
	}
	
}
}


