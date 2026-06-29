/*
1 ----5
2 ---45
3 --345
4 -2345
5 12345
6 -2345
7 --345
8 ---45
9 ----5
 */
class Special37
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

                          for(int j=n-i+1;j<=n;j++)
                              System.out.print(j);
                     }	
                     else
                     {
                           for(int j=i;j>n;j--)
                              System.out.print(" ");

                          for(int j=i-n+1;j<=n;j++)
                              System.out.print(j);
                     }
                     System.out.println();
             }
       }
}
