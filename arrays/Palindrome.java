package arrays;

public class Palindrome {
	public static void main(String[] args) {
		
		int [] arr= {10,20,30,40,30,20,10};
		
		System.out.print(checkPalindrome(arr));
	}
		public static boolean checkPalindrome(int[] arr) 
		{
			int i=0,j=arr.length-1;
			while(i<j)
			{
				if(arr[i]==arr[j])
				{
					i++;
					j--;
				}
				else {
					break;
				}
			}
			if(i>=j) {
				System.out.println("Given String is palindrome");
			
			}
			else {
				System.out.println("Given String is not palindrome");
			}
			return i>=j;
	}

}
		
	

	
		
