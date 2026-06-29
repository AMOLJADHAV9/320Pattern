/*
1   12345
2    1234
3     123
4      12
5       1
6      12
7     123
8    1234
9   12345
*/
class Special48
{
     public static void main(String args[])        
       {
             int n =5;
             for(int i=1;i<=(n*2)-1;i++)
              {
                    if(i<=n)
                     {
                          for(int j=i;j>1;j--)
                             System.out.print(" ");

                          for(int j=1;j<=n-i+1;j++)
                              
                                    System.out.print(j);
                     }	
                     else
                     {
                           for(int j=i;j<(n*2)-1;j++)
                              System.out.print(" ");

                          for(int j=1;j<=i-n+1;j++)
                               
                                   System.out.print(j);
                     }
                     System.out.println();
             }
       }
}
