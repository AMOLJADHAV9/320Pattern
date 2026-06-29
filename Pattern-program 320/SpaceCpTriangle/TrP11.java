/*
----1
---121
--32123
-4321234
543212345

*/

class TrP11
{
	public static void main(String args[])
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=i;j<n; j++)
			System.out.print(" ");

			for(int j=i; j>=1; j--)
			if(j%2!=0)
			System.out.print(j);
			
			
			for(int j=2; j<=i; j++)
			System.out.print(j);
			

			
					
		System.out.println();
		}
	}	

}