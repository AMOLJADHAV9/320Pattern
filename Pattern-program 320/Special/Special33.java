/*
1    ----5
2    ---44
3    --333
4    -2222
5    11111
6    -2222
7    --333
8    ---44
9    ----5
*/
class Special33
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

                          for(int j=i;j>=1;j--)
                              System.out.print(n-i+1);
                     }	
                     else
                     {
                           for(int j=i;j>n;j--)
                              System.out.print(" ");

                          for(int j=i;j<=(2*n)-1;j++)
                              System.out.print(i-n+1);
                     }
                     System.out.println();
             }
       }
}
