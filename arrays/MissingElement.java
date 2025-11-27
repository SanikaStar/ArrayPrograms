package arrays;
public class MissingElement {
	public static void main(String[] args) {
		int[] a= {1,2,3,4,6,7,8};
		
		int max=Integer.MIN_VALUE;
		int arraysSum=0;
		for(int i=0;i<a.length;i++)
		{
			arraysSum+=a[i];
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("Max Value:"+max);
		int sumOfNat=max*(max+1)/2;
		System.out.println("missing element:"+(sumOfNat-arraysSum));

	}
	
}
