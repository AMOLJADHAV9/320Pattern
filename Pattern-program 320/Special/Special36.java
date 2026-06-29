/*
1 ----5
2 ---54
3 --543
4 -5432
5 54321
6 -5432
7 --543
8 ---54
9 ----5
*/
class Special36
{
     public static void main(String args[])        
       {
             int n =5;
             for(int i=1;i<=(n*2)-1;i++)
              {
                    if(i<=n)
                     {
                          for(int j=i;j<n;j++)
                              System.out.print(" ");

                          for(int j=n;j>=n-i+1;j--)
                              System.out.print(j);
                     }	
                     else
                     {
                           for(int j=i;j>n;j--)
                              System.out.print(" ");

                          for(int j=n;j>=i-n+1;j--)
                              System.out.print(j);
                     }
                     System.out.println();
             }
       }
}
