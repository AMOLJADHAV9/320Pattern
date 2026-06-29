class DSpaceAC5
{
	public static void main(String args[])
	{
		int n=5;
		int count1=n;
		int count2=1;
		for(int i=n; i>=1; i--)
		{
			int c1=count1;
			int c2=count2;
			
			for(int j=i; j>=1; j--)
			{
			System.out.print((char)(c1+64)+""+(char)(c2+96)+"\t");
			c1--;
			c2+=(n-(j-1))  e ;	
			
			
			}
			System.out.println();
			count1+=i-1;
			count2+=i;
		}
	}
}