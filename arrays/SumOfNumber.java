package arrays;

public class SumOfNumber {
	public static void main(String[] args) {
		int [] arr= {10,20,30,40,50};
		
		System.out.println(SumOfNumber1(arr));
	}
		
		public static int SumOfNumber1(int [] arr) {
			int sum=0;
			for(int i=0;i<arr.length;i++) {
				sum=sum+arr[i];
		}
			return sum;
	}

}
