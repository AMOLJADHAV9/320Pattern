/*
1   EdCbA
2    EdCb
3     EdC
4      Ed
5       E
6      Ed
7     EdC
8    EdCb
9   EdCbA
*/

class Special56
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

                          for(int j=n;j>=i;j--)
                               if(j%2!=0)
                                    System.out.print((char)(j+64));
                               else
                                    System.out.print((char)(j+96));
                     }	
                     else
                     {
                           for(int j=i;j<(n*2)-1;j++)
                              System.out.print(" ");

                          for(int j=n;j>=(n*2)-i;j--)
                               if(j%2!=0)
                                   System.out.print((char)(j+64));
                                else
                                   System.out.print((char)(j+96));
                     }
                     System.out.println();
             }
       }
}
