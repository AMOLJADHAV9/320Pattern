/*
EdCbAbCdE
 EdCbCdE
  EdCdE
   EdE
    E
   EdE
  EdCdE
 EdCbCdE
EdCbAbCdE
*/

class TrP34
{
	public static void main(String args[])
	{
		int n=5;
		for(int i=n; i>=1; i--)
		{
			for(int j=i; j<n; j++)
			System.out.print(" ");

			for(int j=n; j>=n-i+1*2-1; j--)
			if(j%2!=0)
			System.out.print((char)(j+64));
			else
			System.out.print((char)(j+96));
			
			for(int j=n-i+2; j<=n; j++)
			if(j%2!=0)
			System.out.print((char)(j+64));
			else
			System.out.print((char)(j+96));

			

			
		System.out.println();
		}
		for(int i=2; i<=n; i++)
		{
			for(int j=i; j<n; j++)
			System.out.print(" ");

			for(int j=n; j>=n-i+1*2-1; j--)
			if(j%2!=0)
			System.out.print((char)(j+64));
			else
			System.out.print((char)(j+96));
			
			for(int j=n-i+2; j<=n; j++)
			if(j%2!=0)
			System.out.print((char)(j+64));
			else
			System.out.print((char)(j+96));

			

			
		System.out.println();
		}

		
	
	}	

}