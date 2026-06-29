/*
1   EEEEE
2    dddd
3     CCC
4      dd
5       A
6      bb
7     CCC
8    dddd
9   EEEEE
*/



class Special52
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

                          for(int j=i;j<=n;j++)
                               if(i%2!=0)
                                    System.out.print((char)(n-i+1+64));
                               else
                                    System.out.print((char)(n-i+1+96));
                     }	
                     else
                     {
                           for(int j=i;j<(n*2)-1;j++)
                              System.out.print(" ");

                          for(int j=(n*2)-i;j<=n;j++)
                               if(i%2!=0)
                                   System.out.print((char)(i-n+1+64));
                                else
                                   System.out.print((char)(i-n+1+96));
                     }
                     System.out.println();
             }
       }
}
