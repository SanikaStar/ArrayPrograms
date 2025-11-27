package arrays;

import java.util.Arrays;

public class RemoveIndex {
	public static void main(String[] args) {
		int [] a= {5,3,6,7,8,2};
		System.out.println(Arrays.toString(removeIndex(a,2)));
	}
	public static int [] removeIndex(int [] a, int index)
	{
		int [] ans=new int[a.length-1];

			if(index>=0 && index<a.length)
			{
								for(int i=0;i<a.length;i++)
				{
					if(index>i)
					{
						ans[i]=a[i];
					}
					else if(i>index)
					{
						ans[i-1]=a[i];
					}
				}
			}
			return ans;

			
		}
	}


