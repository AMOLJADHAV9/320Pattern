/*
E-------E
dd-----dd
CCC---CCC
bbbb-bbbb
AAAAAAAAA*/


class P19
{
	public static void main(String args[])
	{
		int n=5;
		
		for(int i=1; i<=n; i++)
		{
		if(i==n)
		{
		for(int j=1; j<=n*2-1; j++)
		if(i%2!=0)
		System.out.print((char)((n-i+1)+64));
		else
		System.out.print((char)((n-i+1)+96));
		}
		else
		{
		for(int j=i; j>=1; j--)
		if(i%2!=0)
		System.out.print((char)((n-i+1)+64));
		else
		System.out.print((char)((n-i+1)+96));

		
		for(int j=1; j<=((n-i)*2)-1; j++)
		System.out.print("-");

		for(int j=i; j>=1; j--)
		if(i%2!=0)
		System.out.print((char)((n-i+1)+64));
		else
		System.out.print((char)((n-i+1)+96));

		}
		System.out.println();
	
		}
	}
}