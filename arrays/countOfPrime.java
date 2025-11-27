package arrays;

public class countOfPrime {
	public static void main(String[] args) {
		int [] ar= {11,17,13,33,22,71};
		int count=0;
		for(int i=0;i<ar.length;i++) {
			if(PrimeCount(ar[i])) {
				count++;
			}
		}
		System.out.println("Count of prime number is:"+count);
		
	}
	public static boolean PrimeCount(int num)
	{
		if(num<=1) {
			return false;
		}
		for(int i=2;i<num;i++) {
			if(num%2==0) {
				return false;
			}
		}
		return true;
	}

}
