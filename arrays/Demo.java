package arrays;

public class Demo {
	public static void main(String[] args) {
		String name="sanika";
		
		int len=name.length();
		String name2=name;
		for(int i=0;i<=len;i++)
		{
			name2=name2.charAt(len-1)+name2.substring(0,len-1);
			System.out.println(name2);
		}
	}

}
