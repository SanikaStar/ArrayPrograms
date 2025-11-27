package arrays;


public class FrequencyOfElement {
	public static void main(String[] args) {
		int [] a= {10,-3,6,4,-3,10,4,8,6,4,6};
		int [] count=new int [a.length];
	
		for(int i=0;i<a.length;i++)
		{
			int ct=0;
			if(count[i]!=-1)
			{
				for(int j=i+1;j<a.length;j++)
				{
					if(a[i]==a[j])
					{
						ct++;
						count[j]=-1;
					}
					count[i]=ct;
				}
			}
		}
		for(int i=0;i<count.length;i++)
		{
			if(count[i]!=-1)
			{
				System.out.println(a[i]+ " repeated for "+count[i]);
			}
		}
	}

}
