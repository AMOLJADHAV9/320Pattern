class CP11
{
	public static void main(String args[])
	{
		int n=5;
		int count=1;
		for(int i=1; i<=n;i++)
		{
			 
			for(int j=n; j>=i;j--)
			{
				if(i%2!=0)
				{
					System.out.print(1);
				}
				else
				{
					System.out.print((char)(count+64));
					count++;
				}
			}
			System.out.println();
		}
	}
}