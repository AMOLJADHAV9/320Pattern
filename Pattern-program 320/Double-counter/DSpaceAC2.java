class DSpaceAC2
{
	public static void main(String args[])
	{
		int n=5;
		int count1=(n*(n+1))/2;
		int count2=count1;
		for(int i=n; i>=1; i--)
		{
			int c1=count1;
			int c2=count2;
			
			for(int j=i; j>=1; j--)
			{
			System.out.print((char)(c1+64)+""+(char)(c2+64)+"\t");
			c1-=(n-j+1);
			c2-=(j-i+n);	
			
			
			}
			System.out.println();
			count1-=(n-i+2);
			count2--;
		}
	}
}